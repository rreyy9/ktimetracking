package com.ktimetracking;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class KTimeTrackingPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(KTimeTrackingPlugin.class);
		RuneLite.main(args);
	}
}