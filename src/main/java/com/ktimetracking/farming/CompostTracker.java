package com.ktimetracking.farming;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import javax.annotation.Nullable;
import net.runelite.client.config.ConfigManager;

@Singleton
public class CompostTracker
{
	@Inject private ConfigManager configManager;
	@Inject private FarmingWorld farmingWorld;

	private static String configKey(FarmingPatch fp)
	{
		return fp.configKey() + "." + KTimeTrackingConfig.COMPOST;
	}

	public void setCompostState(FarmingPatch fp, CompostState state)
	{
		if (state == null || state == CompostState.NONE)
		{
			configManager.unsetRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, configKey(fp));
		}
		else
		{
			configManager.setRSProfileConfiguration(KTimeTrackingConfig.CONFIG_GROUP, configKey(fp), state);
		}
	}

	@Nullable
	public CompostState getCompostState(FarmingPatch fp)
	{
		return configManager.getRSProfileConfiguration(
			KTimeTrackingConfig.CONFIG_GROUP, configKey(fp), CompostState.class);
	}
}
