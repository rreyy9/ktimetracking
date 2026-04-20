package com.ktimetracking.farming;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.MenuAction;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.MenuOptionClicked;
import net.runelite.api.widgets.Widget;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;

@Singleton
public class PaymentTracker
{
	private static final String FALADOR_DIARY_TEXT =
		"The gardener protects your tree for you, free of charge, as a token of gratitude for completing the Falador elite diary.";

	@Inject private Client client;
	@Inject private ConfigManager configManager;
	@Inject private FarmingWorld farmingWorld;

	private static String configKey(FarmingPatch fp)
	{
		return fp.configKey() + "." + KTimeTrackingConfig.PROTECTED;
	}

	public void setProtectedState(FarmingPatch fp, boolean state)
	{
		if (!state)
		{
			configManager.unsetRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, configKey(fp));
		}
		else
		{
			configManager.setRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, configKey(fp), state);
		}
	}

	public boolean getProtectedState(FarmingPatch fp)
	{
		return Boolean.TRUE.equals(configManager.getRSProfileConfiguration(
			KTimeTrackingConfig.CONFIG_GROUP, configKey(fp), Boolean.class));
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		if (event.getType() != ChatMessageType.GAMEMESSAGE
			|| !event.getMessage().equals(FALADOR_DIARY_TEXT))
		{
			return;
		}

		for (FarmingRegion region : farmingWorld.getRegionsForLocation(
			client.getLocalPlayer().getWorldLocation()))
		{
			if (region.getName().equals("Falador"))
			{
				for (FarmingPatch patch : region.getPatches())
				{
					if (patch.getImplementation() == PatchImplementation.TREE
						&& !getProtectedState(patch))
					{
						setProtectedState(patch, true);
					}
				}
			}
		}
	}
}
