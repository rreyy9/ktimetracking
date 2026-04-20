package com.ktimetracking.farming;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import com.ktimetracking.SummaryState;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import lombok.Getter;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.ChatMessage;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;

@Singleton
public class FarmingContractManager
{
	private static final Pattern CONTRACT_STARTED = Pattern.compile(
		"You've been assigned to grow (an?|some) (.+) for the Farming Guild\\.");
	private static final String CONTRACT_KEY = "farmingContract";

	@Inject private Client client;
	@Inject private ConfigManager configManager;
	@Inject private FarmingTracker farmingTracker;
	@Inject private FarmingWorld farmingWorld;
	@Inject private KTimeTrackingConfig config;

	@Getter @Nullable
	private Produce contract;

	@Getter
	private SummaryState summary = SummaryState.UNKNOWN;

	@Getter
	private CropState contractCropState = CropState.EMPTY;

	@Getter
	private long completionTime = -1;

	public void loadContractFromConfig()
	{
		String stored = configManager.getRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, CONTRACT_KEY);
		contract = stored != null ? Produce.getByContractName(stored) : null;
		updateSummary();
	}

	public void setContract(@Nullable Produce produce)
	{
		this.contract = produce;
		if (produce != null)
		{
			configManager.setRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, CONTRACT_KEY, produce.getContractName());
		}
		else
		{
			configManager.unsetRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, CONTRACT_KEY);
		}
		updateSummary();
	}

	public String getContractName()
	{
		return contract != null ? contract.getName() : "None";
	}

	public boolean updateData(WorldPoint location)
	{
		updateSummary();
		return false;
	}

	private void updateSummary()
	{
		if (contract == null)
		{
			summary = SummaryState.UNKNOWN;
			completionTime = -1;
			return;
		}

		// Find the matching patch for this contract produce
		for (var entry : farmingWorld.getTabs().entrySet())
		{
			for (FarmingPatch patch : entry.getValue())
			{
				PatchPrediction prediction = farmingTracker.predictPatch(patch);
				if (prediction == null)
				{
					continue;
				}

				if (prediction.getProduce() == contract)
				{
					contractCropState = prediction.getCropState();
					completionTime = prediction.getDoneEstimate();

					switch (prediction.getCropState())
					{
						case HARVESTABLE:
							summary = SummaryState.COMPLETED;
							return;
						case GROWING:
							summary = SummaryState.IN_PROGRESS;
							return;
						case DISEASED:
						case DEAD:
							summary = SummaryState.IN_PROGRESS;
							return;
						case EMPTY:
							summary = SummaryState.EMPTY;
							return;
						default:
							summary = SummaryState.UNKNOWN;
					}
					return;
				}
			}
		}

		summary = SummaryState.UNKNOWN;
	}

	public boolean shouldHighlightFarmingTabPanel(FarmingPatch patch)
	{
		if (contract == null)
		{
			return false;
		}
		PatchPrediction prediction = farmingTracker.predictPatch(patch);
		return prediction != null && prediction.getProduce() == contract;
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		if (event.getType() != ChatMessageType.GAMEMESSAGE)
		{
			return;
		}

		Matcher m = CONTRACT_STARTED.matcher(event.getMessage());
		if (m.matches())
		{
			String produceName = m.group(2);
			Produce found = Produce.getByContractName(produceName);
			if (found != null)
			{
				setContract(found);
			}
		}
	}
}
