package com.ktimetracking.farming;

import com.google.inject.Singleton;
import com.ktimetracking.Tab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.gameval.NpcID;
import net.runelite.api.gameval.VarbitID;

@Singleton
public class FarmingWorld
{
	private final Map<Integer, List<FarmingRegion>> regions = new HashMap<>();
	private final Map<Tab, Set<FarmingPatch>> tabs = new EnumMap<>(Tab.class);

	public FarmingWorld()
	{
		for (Tab tab : Tab.FARMING_TABS)
		{
			tabs.put(tab, new LinkedHashSet<>());
		}

		// ---------------------------------------------------------------
		// Region definitions — mirrored from RuneLite upstream
		// ---------------------------------------------------------------
		add(new FarmingRegion("Al Kharid", 13106, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.CACTUS, NpcID.FARMING_GARDENER_CACTUS)
		), 13362, 13105);

		add(new FarmingRegion("Ardougne", 10290, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.BUSH, NpcID.FARMING_GARDENER_BUSH_4)
		), 10546);

		add(new FarmingRegion("Ardougne", 10548, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.KRAGEN, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.KRAGEN, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST)
		));

		add(new FarmingRegion("Brimhaven", 11058, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.FRUIT_TREE, NpcID.GARTH),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.SPIRIT_TREE, NpcID.FARMING_GARDENER_SPIRIT_TREE_3)
		), 11057);

		add(new FarmingRegion("Catherby", 11062, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.DANTAERA, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.DANTAERA, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST)
		), 11061, 11318, 11317);

		add(new FarmingRegion("Catherby", 11317, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.FRUIT_TREE, NpcID.FARMING_GARDENER_FRUIT_TREE_1)
		));

		add(new FarmingRegion("Champions' Guild", 12596, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.BUSH, NpcID.FARMING_GARDENER_BUSH_1)
		));

		add(new FarmingRegion("Draynor Manor", 12340, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.BELLADONNA)
		));

		add(new FarmingRegion("Entrana", 11060, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HOPS, NpcID.FARMING_GARDENER_HOPS_1)
		), 11316);

		add(new FarmingRegion("Etceteria", 10300, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.BUSH, NpcID.FARMING_GARDENER_BUSH_5),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.SPIRIT_TREE, NpcID.FARMING_GARDENER_SPIRIT_TREE_2)
		));

		add(new FarmingRegion("Falador", 11828, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.ELSTAN, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.ELSTAN, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST)
		), 12084);

		add(new FarmingRegion("Falador", 12083, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_1)
		));

		add(new FarmingRegion("Farming Guild", 4922, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.FARMING_GUILD_GARDENER_ALLOTMENT, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.FARMING_GUILD_GARDENER_ALLOTMENT, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_F, PatchImplementation.BUSH, NpcID.FARMING_GUILD_GARDENER_BUSH),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_G, PatchImplementation.TREE, NpcID.FARMING_GUILD_GARDENER_TREE),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_H, PatchImplementation.FRUIT_TREE, NpcID.FARMING_GUILD_GARDENER_FRUIT_TREE),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_I, PatchImplementation.CELASTRUS, NpcID.FARMING_GUILD_GARDENER_CELASTRUS),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_J, PatchImplementation.REDWOOD, NpcID.FARMING_GUILD_GARDENER_REDWOOD),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_K, PatchImplementation.CACTUS, NpcID.FARMING_GUILD_GARDENER_CACTUS),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_L, PatchImplementation.HESPORI),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_M, PatchImplementation.ANIMA),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_N, PatchImplementation.BIG_COMPOST)
		), 4666, 4667, 4668, 4669, 4670, 4671, 4672, 4673, 4674, 4675, 4676, 4677, 4678, 4923, 4924, 4925, 4926, 4927, 4928, 4929, 4930, 4931, 5178, 5179, 5180, 5181, 5182, 5183, 5184, 5185, 5186);

		add(new FarmingRegion("Gnome Stronghold", 9781, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_2),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.FRUIT_TREE, NpcID.FARMING_GARDENER_FRUIT_TREE_2)
		), 9782, 10037, 10038);

		add(new FarmingRegion("Harmony Island", 15148, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.HERB)
		));

		add(new FarmingRegion("Hosidius", 6968, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.FARMING_HOSIDIUS_GARDENER, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.FARMING_HOSIDIUS_GARDENER, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST)
		), 6724, 7224, 6723);

		add(new FarmingRegion("Hosidius", 6710, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.GRAPES)
		), 6711);

		add(new FarmingRegion("Lletya", 9265, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.FRUIT_TREE, NpcID.FARMING_GARDENER_FRUIT_TREE_3)
		));

		add(new FarmingRegion("Lumbridge", 12851, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HOPS, NpcID.FARMING_GARDENER_HOPS_2)
		));

		add(new FarmingRegion("Morytania", 14488, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.ALLOTMENT, NpcID.LYRA, 0),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.ALLOTMENT, NpcID.LYRA, 1),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.FLOWER),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.HERB),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.COMPOST)
		), 14487, 14232, 14233);

		add(new FarmingRegion("Morytania", 13622, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.FRUIT_TREE, NpcID.FARMING_GARDENER_FRUIT_TREE_4),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.SPIRIT_TREE, NpcID.FARMING_GARDENER_SPIRIT_TREE_4)
		));

		add(new FarmingRegion("Port Sarim", 12082, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.SPIRIT_TREE, NpcID.FARMING_GARDENER_SPIRIT_TREE_1)
		));

		add(new FarmingRegion("Seers' Village", 10806, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HOPS, NpcID.FARMING_GARDENER_HOPS_3)
		));

		add(new FarmingRegion("Taverley", 11573, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_3),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.HERB)
		), 11574);

		add(new FarmingRegion("Troll Stronghold", 11321, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HERB)
		));

		add(new FarmingRegion("Varrock", 12854, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_4)
		));

		add(new FarmingRegion("Yanille", 10288, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HOPS, NpcID.FARMING_GARDENER_HOPS_4)
		));

		add(new FarmingRegion("Canifis", 13878, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_5)
		));

		add(new FarmingRegion("Fossil Island", 14650, false,
			new FarmingPatch("North", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.HARDWOOD_TREE, NpcID.FARMING_GARDENER_HARDWOOD_TREE_1),
			new FarmingPatch("Middle", VarbitID.FARMING_TRANSMIT_B, PatchImplementation.HARDWOOD_TREE, NpcID.FARMING_GARDENER_HARDWOOD_TREE_2),
			new FarmingPatch("South", VarbitID.FARMING_TRANSMIT_C, PatchImplementation.HARDWOOD_TREE, NpcID.FARMING_GARDENER_HARDWOOD_TREE_3),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_D, PatchImplementation.SEAWEED),
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_E, PatchImplementation.SEAWEED)
		), 14651, 14652, 14906, 14907, 15162, 15163);

		add(new FarmingRegion("Zeah Woodland", 6037, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.BUSH, NpcID.FARMING_GARDENER_BUSH_3)
		), 5781);

		add(new FarmingRegion("Corsair Cove", 10028, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.TREE, NpcID.FARMING_GARDENER_TREE_6)
		));

		add(new FarmingRegion("Prifddinas", 12894, false,
			new FarmingPatch("", VarbitID.FARMING_TRANSMIT_A, PatchImplementation.CRYSTAL_TREE)
		), 12895, 13150, 13151);
	}

	private void add(FarmingRegion region, int... extraRegionIDs)
	{
		// Register under primary region ID
		regions.computeIfAbsent(region.getRegionID(), k -> new ArrayList<>()).add(region);

		// Register under any extra region IDs
		for (int id : extraRegionIDs)
		{
			regions.computeIfAbsent(id, k -> new ArrayList<>()).add(region);
		}

		// Index patches into their tab sets
		for (FarmingPatch patch : region.getPatches())
		{
			Tab tab = patch.getImplementation().getTab();
			if (tab != null && tabs.containsKey(tab))
			{
				tabs.get(tab).add(patch);
			}
		}
	}

	public Collection<FarmingRegion> getRegionsForLocation(WorldPoint location)
	{
		List<FarmingRegion> result = regions.get(location.getRegionID());
		if (result == null)
		{
			return Collections.emptyList();
		}
		return result;
	}

	public Map<Tab, Set<FarmingPatch>> getTabs()
	{
		return Collections.unmodifiableMap(tabs);
	}
}
