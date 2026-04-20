package com.ktimetracking.hunter;

import com.google.common.collect.ImmutableSet;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import com.ktimetracking.SummaryState;
import com.ktimetracking.TabContentPanel;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.AccessLevel;
import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.coords.WorldPoint;
import net.runelite.client.Notifier;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.game.ItemManager;

@Singleton
public class BirdHouseTracker
{
	// 50 minutes per birdhouse cycle
	static final int BIRD_HOUSE_DURATION = (int) Duration.ofMinutes(50).getSeconds();

	private static final ImmutableSet<Integer> FOSSIL_ISLAND_REGIONS = ImmutableSet.of(
		14650, 14651, 14652, 14906, 14907, 15162, 15163);

	@Inject private Client client;
	@Inject private ItemManager itemManager;
	@Inject private ConfigManager configManager;
	@Inject private KTimeTrackingConfig config;
	@Inject private Notifier notifier;

	@Getter(AccessLevel.PACKAGE)
	private final ConcurrentMap<BirdHouseSpace, BirdHouseData> birdHouseData = new ConcurrentHashMap<>();

	@Getter
	private SummaryState summary = SummaryState.UNKNOWN;

	@Getter
	private long completionTime = -1;

	public BirdHouseTabPanel createTabPanel()
	{
		return new BirdHouseTabPanel(configManager, itemManager, this, config);
	}

	public void loadFromConfig()
	{
		birdHouseData.clear();

		for (BirdHouseSpace space : BirdHouseSpace.values())
		{
			String key = KTimeTrackingConfig.BIRD_HOUSE + "." + space.getVarp();
			String storedValue = configManager.getRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, key);

			if (storedValue != null)
			{
				String[] parts = storedValue.split(":");
				if (parts.length == 2)
				{
					try
					{
						int varp = Integer.parseInt(parts[0]);
						long timestamp = Long.parseLong(parts[1]);
						birdHouseData.put(space, new BirdHouseData(space, varp, timestamp));
					}
					catch (NumberFormatException ignored)
					{
					}
				}
			}
		}

		updateCompletionTime();
	}

	/**
	 * Updates tracker data when the player is on Fossil Island.
	 * Returns true if any data changed.
	 */
	public boolean updateData(WorldPoint location)
	{
		if (!FOSSIL_ISLAND_REGIONS.contains(location.getRegionID()) || location.getPlane() != 0)
		{
			return false;
		}

		boolean changed = false;
		final Map<BirdHouseSpace, BirdHouseData> newData = new HashMap<>();
		final long now = Instant.now().getEpochSecond();
		int removalCount = 0;

		for (BirdHouseSpace space : BirdHouseSpace.values())
		{
			int varp = client.getVarpValue(space.getVarp());
			BirdHouseData oldData = birdHouseData.get(space);
			int oldVarp = oldData == null ? -1 : oldData.getVarp();

			if (varp != oldVarp)
			{
				newData.put(space, new BirdHouseData(space, varp, now));
				changed = true;
			}

			if (varp <= 0 && oldVarp > 0)
			{
				removalCount++;
			}
		}

		// Guard against transient zeroing of varps on region load
		if (removalCount > 2)
		{
			return false;
		}

		if (changed)
		{
			birdHouseData.putAll(newData);
			updateCompletionTime();
			saveToConfig(newData);
		}

		return changed;
	}

	/**
	 * Checks if bird houses just became ready; fires notification if so.
	 * Returns true if summary state changed.
	 */
	public boolean checkCompletion()
	{
		if (summary == SummaryState.IN_PROGRESS && completionTime < Instant.now().getEpochSecond())
		{
			summary = SummaryState.COMPLETED;
			completionTime = 0;
			notifier.notify(config.birdHouseNotification(), "Your bird houses are ready to be dismantled.");
			return true;
		}
		return false;
	}

	private void updateCompletionTime()
	{
		if (birdHouseData.isEmpty())
		{
			summary = SummaryState.UNKNOWN;
			completionTime = -1;
			return;
		}

		boolean allEmpty = true;
		long maxTime = 0;

		for (BirdHouseData data : birdHouseData.values())
		{
			// varp == 0 → empty slot; varp % 3 == 0 → seeded
			if (data.getVarp() != 0)
			{
				allEmpty = false;
			}
			if (data.getVarp() > 0 && data.getVarp() % 3 == 0)
			{
				maxTime = Math.max(maxTime, data.getTimestamp() + BIRD_HOUSE_DURATION);
			}
		}

		if (allEmpty)
		{
			summary = SummaryState.EMPTY;
			completionTime = 0;
		}
		else if (maxTime <= Instant.now().getEpochSecond())
		{
			summary = SummaryState.COMPLETED;
			completionTime = 0;
		}
		else
		{
			summary = SummaryState.IN_PROGRESS;
			completionTime = maxTime;
		}
	}

	private void saveToConfig(Map<BirdHouseSpace, BirdHouseData> data)
	{
		for (BirdHouseData d : data.values())
		{
			String key = KTimeTrackingConfig.BIRD_HOUSE + "." + d.getSpace().getVarp();
			configManager.setRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, key,
				d.getVarp() + ":" + d.getTimestamp());
		}
	}
}
