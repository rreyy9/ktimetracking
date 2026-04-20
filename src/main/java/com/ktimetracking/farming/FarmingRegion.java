package com.ktimetracking.farming;

import lombok.Getter;
import net.runelite.api.coords.WorldPoint;

@Getter
public class FarmingRegion
{
	private final String name;
	private final int regionID;
	private final boolean useWorldPoint;
	private final FarmingPatch[] patches;

	FarmingRegion(String name, int regionID, boolean useWorldPoint, FarmingPatch... patches)
	{
		this.name = name;
		this.regionID = regionID;
		this.useWorldPoint = useWorldPoint;
		this.patches = patches;

		for (FarmingPatch patch : patches)
		{
			patch.setRegion(this);
		}
	}

	/**
	 * Override to add custom in-bounds logic for a region (e.g. Catherby upstairs).
	 */
	public boolean isInBounds(WorldPoint loc)
	{
		return true;
	}
}
