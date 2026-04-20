package com.ktimetracking.farming;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import com.ktimetracking.SummaryState;
import com.ktimetracking.Tab;
import java.time.Instant;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.widgets.WidgetModalMode;
import net.runelite.client.Notifier;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.game.ItemManager;

@Singleton
@Slf4j
public class FarmingTracker
{
	@Inject private Client client;
	@Inject private ConfigManager configManager;
	@Inject private KTimeTrackingConfig config;
	@Inject private FarmingWorld farmingWorld;
	@Inject private CompostTracker compostTracker;
	@Inject private PaymentTracker paymentTracker;
	@Inject private ItemManager itemManager;
	@Inject private Notifier notifier;

	private final Map<Tab, SummaryState> summaries = new EnumMap<>(Tab.class);
	private final Map<Tab, Long> completionTimes = new EnumMap<>(Tab.class);

	private Collection<FarmingRegion> lastRegions;

	public FarmingNextTickPanel createTabPanel(Tab tab, FarmingContractManager contractManager)
	{
		return new FarmingNextTickPanel(this, compostTracker, paymentTracker, itemManager,
			configManager, config, farmingWorld.getTabs().get(tab), contractManager);
	}

	/**
	 * Called each game tick when in a farming region. Returns true if any data changed.
	 */
	public boolean updateData(WorldPoint location, int timeSinceModalClose)
	{
		// Varbits are unreliable while a modal is open
		for (var widgetNode : client.getComponentTable())
		{
			if (widgetNode.getModalMode() != WidgetModalMode.NON_MODAL)
			{
				return false;
			}
		}

		boolean changed = false;
		Collection<FarmingRegion> newRegions = farmingWorld.getRegionsForLocation(location);

		if (!newRegions.equals(lastRegions))
		{
			lastRegions = newRegions;
		}

		String profileKey = configManager.getRSProfileKey();
		if (profileKey == null)
		{
			return false;
		}

		long now = Instant.now().getEpochSecond();

		for (FarmingRegion region : newRegions)
		{
			if (!region.isInBounds(location))
			{
				continue;
			}

			for (FarmingPatch patch : region.getPatches())
			{
				int varbitValue = client.getVarbitValue(patch.getVarbit());
				String key = patch.configKey();
				String stored = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profileKey, key);

				String newValue = varbitValue + ":" + now;

				// Update only if value portion changed
				boolean valueChanged = stored == null || !stored.startsWith(varbitValue + ":");
				if (valueChanged)
				{
					configManager.setConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profileKey, key, newValue);
					changed = true;
				}
			}
		}

		// Also calibrate farm tick offset if we just crossed a tick
		if (changed)
		{
			updateCompletionTime();
		}

		return changed;
	}

	public void loadCompletionTimes()
	{
		summaries.clear();
		completionTimes.clear();
		lastRegions = null;
		updateCompletionTime();
	}

	public SummaryState getSummary(Tab patchType)
	{
		SummaryState s = summaries.get(patchType);
		return s == null ? SummaryState.UNKNOWN : s;
	}

	public long getCompletionTime(Tab patchType)
	{
		Long t = completionTimes.get(patchType);
		return t == null ? -1 : t;
	}

	private void updateCompletionTime()
	{
		for (Map.Entry<Tab, Set<FarmingPatch>> entry : farmingWorld.getTabs().entrySet())
		{
			Tab tab = entry.getKey();
			long extremum = config.preferSoonest() ? Long.MAX_VALUE : 0;
			boolean allUnknown = true;
			boolean allEmpty = true;

			for (FarmingPatch patch : entry.getValue())
			{
				PatchPrediction prediction = predictPatch(patch);
				if (prediction == null || prediction.getProduce().getItemID() < 0)
				{
					continue;
				}

				allUnknown = false;

				if (prediction.getProduce() != Produce.WEEDS && prediction.getProduce() != Produce.SCARECROW)
				{
					allEmpty = false;
					if (config.preferSoonest())
					{
						extremum = Math.min(extremum, prediction.getDoneEstimate());
					}
					else
					{
						extremum = Math.max(extremum, prediction.getDoneEstimate());
					}
				}
			}

			SummaryState state;
			long completionTime;

			if (allUnknown)
			{
				state = SummaryState.UNKNOWN;
				completionTime = -1;
			}
			else if (allEmpty)
			{
				state = SummaryState.EMPTY;
				completionTime = -1;
			}
			else if (extremum <= Instant.now().getEpochSecond())
			{
				state = SummaryState.COMPLETED;
				completionTime = 0;
			}
			else
			{
				state = SummaryState.IN_PROGRESS;
				completionTime = extremum;
			}

			summaries.put(tab, state);
			completionTimes.put(tab, completionTime);
		}
	}

	@Nullable
	public PatchPrediction predictPatch(FarmingPatch patch)
	{
		return predictPatch(patch, configManager.getRSProfileKey());
	}

	@Nullable
	public PatchPrediction predictPatch(FarmingPatch patch, String profile)
	{
		if (profile == null)
		{
			return null;
		}

		long unixNow = Instant.now().getEpochSecond();
		String key = patch.configKey();
		String stored = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profile, key);

		if (stored == null)
		{
			return null;
		}

		int value = 0;
		long unixTime = 0;
		String[] parts = stored.split(":");
		if (parts.length == 2)
		{
			try
			{
				value = Integer.parseInt(parts[0]);
				unixTime = Long.parseLong(parts[1]);
			}
			catch (NumberFormatException e)
			{
				return null;
			}
		}

		if (unixTime <= 0)
		{
			return null;
		}

		PatchState state = patch.getImplementation().forVarbitValue(value);
		if (state == null)
		{
			return null;
		}

		int stage = state.getStage();
		int stages = state.getProduce().getStages();
		int tickrate = state.getProduce().getTickrate();

		long doneEstimate = 0;
		if (tickrate > 0)
		{
			long tickNow = getTickTime(tickrate, 0, unixNow, profile);
			long tickTime = getTickTime(tickrate, 0, unixTime, profile);
			int delta = (int) ((tickNow - tickTime) / (tickrate * 60L));

			doneEstimate = getTickTime(tickrate, stages - 1 - stage, tickTime, profile);
			stage = Math.min(stage + delta, stages - 1);
		}

		return new PatchPrediction(state.getProduce(), state.getCropState(), stage, stages, doneEstimate);
	}

	public long getTickTime(int tickRate, int ticks, long requestedTime, String profile)
	{
		Integer offsetPrecision = configManager.getConfiguration(
			KTimeTrackingConfig.CONFIG_GROUP, profile, KTimeTrackingConfig.FARM_TICK_OFFSET_PRECISION, int.class);
		Integer offsetTime = configManager.getConfiguration(
			KTimeTrackingConfig.CONFIG_GROUP, profile, KTimeTrackingConfig.FARM_TICK_OFFSET, int.class);

		long offsetSecs = 0;
		if (offsetPrecision != null && offsetTime != null && (offsetPrecision >= tickRate || offsetPrecision >= 40))
		{
			offsetSecs = (offsetTime % tickRate) * 60L;
		}

		long adjusted = requestedTime + offsetSecs;
		long currentTick = adjusted - (adjusted % (tickRate * 60L));
		long goalTick = currentTick + ((long) ticks * tickRate * 60L);

		return goalTick - offsetSecs;
	}

	public void checkCompletion()
	{
		String profile = configManager.getRSProfileKey();
		if (profile == null)
		{
			return;
		}

		long now = Instant.now().getEpochSecond();

		for (Map.Entry<Tab, Set<FarmingPatch>> entry : farmingWorld.getTabs().entrySet())
		{
			for (FarmingPatch patch : entry.getValue())
			{
				String configKey = patch.notifyConfigKey();
				boolean shouldNotify = Boolean.TRUE.equals(
					configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profile, configKey, Boolean.class));

				if (!shouldNotify)
				{
					continue;
				}

				PatchPrediction prediction = predictPatch(patch, profile);
				if (prediction == null || prediction.getDoneEstimate() <= 0)
				{
					continue;
				}

				if (prediction.getDoneEstimate() <= now
					&& prediction.getCropState() == CropState.GROWING)
				{
					notifier.notify(config.farmingNotification(),
						patch.getRegion().getName() + " " + patch.getImplementation().name()
						+ ": " + prediction.getProduce().getName() + " is ready!");
				}
			}
		}
	}
}
