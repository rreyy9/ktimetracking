package com.ktimetracking;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.runelite.api.gameval.ItemID;

@RequiredArgsConstructor
@Getter
public enum Tab
{
	OVERVIEW("Overview", ItemID.DS2_CRANDOR_NOTES),
	CLOCK("Timers & Stopwatches", ItemID.TRAIL_WATCH),
	BIRD_HOUSE("Bird Houses", ItemID.BIRDHOUSE_OAK),
	ALLOTMENT("Allotment Patches", ItemID.CABBAGE),
	FLOWER("Flower Patches", ItemID.FLOWERS_WATERFALL_QUEST_RED),
	HERB("Herb Patches", ItemID.UNIDENTIFIED_RANARR),
	TREE("Tree Patches", ItemID.YEW_LOGS),
	FRUIT_TREE("Fruit Tree Patches", ItemID.PINEAPPLE),
	HOPS("Hops Patches", ItemID.BARLEY),
	BUSH("Bush Patches", ItemID.POISONIVY_BERRIES),
	GRAPE("Grape Patches", ItemID.GRAPES),
	SPECIAL("Special Patches", ItemID.BITTERCAP_MUSHROOM),
	TIME_OFFSET("Farming Tick Offset", ItemID.WATERING_CAN_0);

	public static final Tab[] FARMING_TABS = {HERB, TREE, FRUIT_TREE, SPECIAL, FLOWER, ALLOTMENT, BUSH, GRAPE, HOPS};

	private final String name;
	private final int itemID;
}
