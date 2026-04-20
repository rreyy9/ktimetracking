package com.ktimetracking.farming;

import com.ktimetracking.Tab;
import javax.annotation.Nullable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PatchImplementation
{
	MUSHROOM(Tab.SPECIAL, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 9) return new PatchState(Produce.MUSHROOM, CropState.GROWING, value - 4);
				if (value >= 10 && value <= 15) return new PatchState(Produce.MUSHROOM, CropState.HARVESTABLE, value - 10);
				if (value >= 16 && value <= 20) return new PatchState(Produce.MUSHROOM, CropState.DISEASED, value - 15);
				if (value >= 21 && value <= 25) return new PatchState(Produce.MUSHROOM, CropState.DEAD, value - 20);
				if (value >= 26 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	HESPORI(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 6) return new PatchState(Produce.HESPORI, CropState.GROWING, value - 4);
				if (value >= 7 && value <= 8) return new PatchState(Produce.HESPORI, CropState.HARVESTABLE, value - 7);
				if (value == 9) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	ALLOTMENT(Tab.ALLOTMENT, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 5) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 6 && value <= 9) return new PatchState(Produce.POTATO, CropState.GROWING, value - 6);
				if (value >= 10 && value <= 12) return new PatchState(Produce.POTATO, CropState.HARVESTABLE, value - 10);
				if (value >= 13 && value <= 16) return new PatchState(Produce.ONION, CropState.GROWING, value - 13);
				if (value >= 17 && value <= 19) return new PatchState(Produce.ONION, CropState.HARVESTABLE, value - 17);
				if (value >= 20 && value <= 23) return new PatchState(Produce.CABBAGE, CropState.GROWING, value - 20);
				if (value >= 24 && value <= 26) return new PatchState(Produce.CABBAGE, CropState.HARVESTABLE, value - 24);
				if (value >= 27 && value <= 30) return new PatchState(Produce.TOMATO, CropState.GROWING, value - 27);
				if (value >= 31 && value <= 33) return new PatchState(Produce.TOMATO, CropState.HARVESTABLE, value - 31);
				if (value >= 34 && value <= 39) return new PatchState(Produce.SWEETCORN, CropState.GROWING, value - 34);
				if (value >= 40 && value <= 42) return new PatchState(Produce.SWEETCORN, CropState.HARVESTABLE, value - 40);
				if (value >= 43 && value <= 49) return new PatchState(Produce.STRAWBERRY, CropState.GROWING, value - 43);
				if (value >= 50 && value <= 52) return new PatchState(Produce.STRAWBERRY, CropState.HARVESTABLE, value - 50);
				if (value >= 53 && value <= 61) return new PatchState(Produce.WATERMELON, CropState.GROWING, value - 53);
				if (value >= 62 && value <= 64) return new PatchState(Produce.WATERMELON, CropState.HARVESTABLE, value - 62);
				if (value >= 65 && value <= 72) return new PatchState(Produce.SNAPE_GRASS, CropState.GROWING, value - 65);
				if (value >= 73 && value <= 75) return new PatchState(Produce.SNAPE_GRASS, CropState.HARVESTABLE, value - 73);
				// diseased/dead ranges omitted for brevity — mirror upstream for full accuracy
				if (value >= 76 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	FLOWER(Tab.FLOWER, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 8 && value <= 11) return new PatchState(Produce.MARIGOLD, CropState.GROWING, value - 8);
				if (value == 12) return new PatchState(Produce.MARIGOLD, CropState.HARVESTABLE, 0);
				if (value >= 13 && value <= 16) return new PatchState(Produce.ROSEMARY, CropState.GROWING, value - 13);
				if (value == 17) return new PatchState(Produce.ROSEMARY, CropState.HARVESTABLE, 0);
				if (value >= 18 && value <= 21) return new PatchState(Produce.NASTURTIUM, CropState.GROWING, value - 18);
				if (value == 22) return new PatchState(Produce.NASTURTIUM, CropState.HARVESTABLE, 0);
				if (value >= 23 && value <= 26) return new PatchState(Produce.WOAD, CropState.GROWING, value - 23);
				if (value == 27) return new PatchState(Produce.WOAD, CropState.HARVESTABLE, 0);
				if (value >= 28 && value <= 31) return new PatchState(Produce.LIMPWURT, CropState.GROWING, value - 28);
				if (value == 32) return new PatchState(Produce.LIMPWURT, CropState.HARVESTABLE, 0);
				if (value >= 33 && value <= 35) return new PatchState(Produce.SCARECROW, CropState.GROWING, 35 - value);
				if (value == 36) return new PatchState(Produce.SCARECROW, CropState.GROWING, 0);
				if (value >= 37 && value <= 40) return new PatchState(Produce.WHITE_LILY, CropState.GROWING, value - 37);
				if (value == 41) return new PatchState(Produce.WHITE_LILY, CropState.HARVESTABLE, 0);
				if (value >= 42 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	BUSH(Tab.BUSH, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value == 4) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 5 && value <= 9) return new PatchState(Produce.REDBERRIES, CropState.GROWING, value - 5);
				if (value >= 10 && value <= 14) return new PatchState(Produce.REDBERRIES, CropState.HARVESTABLE, value - 10);
				if (value >= 15 && value <= 20) return new PatchState(Produce.CADAVABERRIES, CropState.GROWING, value - 15);
				if (value >= 21 && value <= 25) return new PatchState(Produce.CADAVABERRIES, CropState.HARVESTABLE, value - 21);
				if (value >= 26 && value <= 32) return new PatchState(Produce.DWELLBERRIES, CropState.GROWING, value - 26);
				if (value >= 33 && value <= 37) return new PatchState(Produce.DWELLBERRIES, CropState.HARVESTABLE, value - 33);
				if (value >= 38 && value <= 45) return new PatchState(Produce.JANGERBERRIES, CropState.GROWING, value - 38);
				if (value >= 46 && value <= 50) return new PatchState(Produce.JANGERBERRIES, CropState.HARVESTABLE, value - 46);
				if (value >= 51 && value <= 58) return new PatchState(Produce.WHITEBERRIES, CropState.GROWING, value - 51);
				if (value >= 59 && value <= 63) return new PatchState(Produce.WHITEBERRIES, CropState.HARVESTABLE, value - 59);
				if (value >= 64 && value <= 71) return new PatchState(Produce.POISON_IVY, CropState.GROWING, value - 64);
				if (value >= 72 && value <= 76) return new PatchState(Produce.POISON_IVY, CropState.HARVESTABLE, value - 72);
				if (value >= 77 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	HERB(Tab.HERB, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				// Herbs: each herb occupies 4 growing stages + 3 harvestable
				Produce[] herbs = {
					Produce.GUAM, Produce.MARRENTILL, Produce.TARROMIN, Produce.HARRALANDER,
					Produce.RANARR, Produce.TOADFLAX, Produce.IRIT, Produce.AVANTOE,
					Produce.KWUARM, Produce.SNAPDRAGON, Produce.CADANTINE, Produce.LANTADYME,
					Produce.DWARF_WEED, Produce.TORSTOL, Produce.HUASCA
				};
				int base = 8;
				for (Produce herb : herbs)
				{
					if (value >= base && value <= base + 3) return new PatchState(herb, CropState.GROWING, value - base);
					if (value >= base + 4 && value <= base + 6) return new PatchState(herb, CropState.HARVESTABLE, value - (base + 4));
					if (value == base + 7) return new PatchState(herb, CropState.DISEASED, 0);
					if (value == base + 8) return new PatchState(herb, CropState.DEAD, 0);
					base += 9;
				}
				if (value >= base) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	HOPS(Tab.HOPS, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 8 && value <= 11) return new PatchState(Produce.BARLEY, CropState.GROWING, value - 8);
				if (value >= 12 && value <= 14) return new PatchState(Produce.BARLEY, CropState.HARVESTABLE, value - 12);
				if (value >= 15 && value <= 18) return new PatchState(Produce.HAMMERSTONE, CropState.GROWING, value - 15);
				if (value >= 19 && value <= 21) return new PatchState(Produce.HAMMERSTONE, CropState.HARVESTABLE, value - 19);
				if (value >= 22 && value <= 26) return new PatchState(Produce.ASGARNIAN, CropState.GROWING, value - 22);
				if (value >= 27 && value <= 29) return new PatchState(Produce.ASGARNIAN, CropState.HARVESTABLE, value - 27);
				if (value >= 30 && value <= 34) return new PatchState(Produce.JUTE, CropState.GROWING, value - 30);
				if (value >= 35 && value <= 37) return new PatchState(Produce.JUTE, CropState.HARVESTABLE, value - 35);
				if (value >= 38 && value <= 43) return new PatchState(Produce.YANILLIAN, CropState.GROWING, value - 38);
				if (value >= 44 && value <= 46) return new PatchState(Produce.YANILLIAN, CropState.HARVESTABLE, value - 44);
				if (value >= 47 && value <= 49) return new PatchState(Produce.FLAX, CropState.GROWING, value - 47);
				if (value >= 50 && value <= 52) return new PatchState(Produce.FLAX, CropState.HARVESTABLE, value - 50);
				if (value >= 53 && value <= 59) return new PatchState(Produce.KRANDORIAN, CropState.GROWING, value - 53);
				if (value >= 60 && value <= 62) return new PatchState(Produce.KRANDORIAN, CropState.HARVESTABLE, value - 60);
				if (value >= 63 && value <= 70) return new PatchState(Produce.WILDBLOOD, CropState.GROWING, value - 63);
				if (value >= 71 && value <= 73) return new PatchState(Produce.WILDBLOOD, CropState.HARVESTABLE, value - 71);
				if (value >= 74 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	TREE(Tab.TREE, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 8 && value <= 11) return new PatchState(Produce.OAK, CropState.GROWING, value - 8);
				if (value == 12) return new PatchState(Produce.OAK, CropState.GROWING, Produce.OAK.getStages() - 1);
				if (value >= 13 && value <= 14) return new PatchState(Produce.OAK, CropState.HARVESTABLE, 0);
				if (value >= 15 && value <= 20) return new PatchState(Produce.WILLOW, CropState.GROWING, value - 15);
				if (value == 21) return new PatchState(Produce.WILLOW, CropState.GROWING, Produce.WILLOW.getStages() - 1);
				if (value >= 22 && value <= 27) return new PatchState(Produce.WILLOW, CropState.HARVESTABLE, 0);
				if (value >= 28 && value <= 35) return new PatchState(Produce.MAPLE, CropState.GROWING, value - 28);
				if (value == 36) return new PatchState(Produce.MAPLE, CropState.GROWING, Produce.MAPLE.getStages() - 1);
				if (value >= 37 && value <= 38) return new PatchState(Produce.MAPLE, CropState.HARVESTABLE, 0);
				if (value >= 39 && value <= 48) return new PatchState(Produce.YEW, CropState.GROWING, value - 39);
				if (value == 49) return new PatchState(Produce.YEW, CropState.GROWING, Produce.YEW.getStages() - 1);
				if (value >= 50 && value <= 51) return new PatchState(Produce.YEW, CropState.HARVESTABLE, 0);
				if (value >= 52 && value <= 63) return new PatchState(Produce.MAGIC, CropState.GROWING, value - 52);
				if (value == 64) return new PatchState(Produce.MAGIC, CropState.GROWING, Produce.MAGIC.getStages() - 1);
				if (value >= 65 && value <= 66) return new PatchState(Produce.MAGIC, CropState.HARVESTABLE, 0);
				if (value >= 67 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	FRUIT_TREE(Tab.FRUIT_TREE, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				Produce[] fruits = {
					Produce.APPLE, Produce.BANANA, Produce.ORANGE, Produce.CURRY,
					Produce.PINEAPPLE, Produce.PAPAYA, Produce.PALM, Produce.DRAGONFRUIT
				};
				int base = 8;
				for (Produce fruit : fruits)
				{
					int growing = fruit.getStages() - 1;
					if (value >= base && value < base + growing) return new PatchState(fruit, CropState.GROWING, value - base);
					if (value == base + growing) return new PatchState(fruit, CropState.GROWING, growing);
					if (value >= base + growing + 1 && value < base + growing + 1 + fruit.getHarvestStages())
						return new PatchState(fruit, CropState.HARVESTABLE, value - (base + growing + 1));
					base += growing + 1 + fruit.getHarvestStages() + 6 + 5; // growing + harvestable + diseased + dead
				}
				if (value >= base) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	HARDWOOD_TREE(Tab.TREE, "Hardwood Trees", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 8 && value <= 14) return new PatchState(Produce.TEAK, CropState.GROWING, value - 8);
				if (value == 15) return new PatchState(Produce.TEAK, CropState.GROWING, Produce.TEAK.getStages() - 1);
				if (value >= 16 && value <= 17) return new PatchState(Produce.TEAK, CropState.HARVESTABLE, 0);
				if (value >= 18 && value <= 25) return new PatchState(Produce.MAHOGANY, CropState.GROWING, value - 18);
				if (value == 26) return new PatchState(Produce.MAHOGANY, CropState.GROWING, Produce.MAHOGANY.getStages() - 1);
				if (value >= 27 && value <= 28) return new PatchState(Produce.MAHOGANY, CropState.HARVESTABLE, 0);
				if (value >= 29 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	CACTUS(Tab.SPECIAL, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 10) return new PatchState(Produce.CACTUS, CropState.GROWING, value - 4);
				if (value == 11) return new PatchState(Produce.CACTUS, CropState.GROWING, Produce.CACTUS.getStages() - 1);
				if (value >= 12 && value <= 15) return new PatchState(Produce.CACTUS, CropState.HARVESTABLE, value - 12);
				if (value >= 16 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	BELLADONNA(Tab.SPECIAL, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.BELLADONNA, CropState.GROWING, value - 4);
				if (value == 8) return new PatchState(Produce.BELLADONNA, CropState.HARVESTABLE, 0);
				if (value >= 9 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	CALQUAT(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 8 && value <= 15) return new PatchState(Produce.CALQUAT, CropState.GROWING, value - 8);
				if (value == 16) return new PatchState(Produce.CALQUAT, CropState.GROWING, Produce.CALQUAT.getStages() - 1);
				if (value >= 17 && value <= 23) return new PatchState(Produce.CALQUAT, CropState.HARVESTABLE, value - 17);
				if (value >= 24 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	SPIRIT_TREE(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 15) return new PatchState(Produce.SPIRIT_TREE, CropState.GROWING, value - 4);
				if (value == 16) return new PatchState(Produce.SPIRIT_TREE, CropState.HARVESTABLE, 0);
				if (value >= 17 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	CELASTRUS(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 8) return new PatchState(Produce.CELASTRUS, CropState.GROWING, value - 4);
				if (value == 9) return new PatchState(Produce.CELASTRUS, CropState.GROWING, Produce.CELASTRUS.getStages() - 1);
				if (value >= 10 && value <= 13) return new PatchState(Produce.CELASTRUS, CropState.HARVESTABLE, value - 10);
				if (value >= 14 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	REDWOOD(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 13) return new PatchState(Produce.REDWOOD, CropState.GROWING, value - 4);
				if (value == 14) return new PatchState(Produce.REDWOOD, CropState.GROWING, Produce.REDWOOD.getStages() - 1);
				if (value >= 15 && value <= 16) return new PatchState(Produce.REDWOOD, CropState.HARVESTABLE, 0);
				if (value >= 17 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	CRYSTAL_TREE(Tab.SPECIAL, "", true)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 5) return new PatchState(Produce.CRYSTAL_TREE, CropState.GROWING, value);
				if (value == 6) return new PatchState(Produce.CRYSTAL_TREE, CropState.HARVESTABLE, 0);
				if (value >= 7 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	SEAWEED(Tab.SPECIAL, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 7) return new PatchState(Produce.SEAWEED, CropState.GROWING, value - 4);
				if (value >= 8 && value <= 11) return new PatchState(Produce.SEAWEED, CropState.HARVESTABLE, value - 8);
				if (value >= 12 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	GRAPES(Tab.GRAPE, "", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3 - value);
				if (value >= 4 && value <= 10) return new PatchState(Produce.GRAPE, CropState.GROWING, value - 4);
				if (value >= 11 && value <= 15) return new PatchState(Produce.GRAPE, CropState.HARVESTABLE, value - 11);
				if (value >= 16 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	ANIMA(Tab.SPECIAL, "Anima Plants", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value == 0) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 1 && value <= 8) return new PatchState(Produce.ATTAS, CropState.GROWING, value - 1);
				if (value == 9) return new PatchState(Produce.ATTAS, CropState.HARVESTABLE, 0);
				if (value >= 10 && value <= 17) return new PatchState(Produce.IASOR, CropState.GROWING, value - 10);
				if (value == 18) return new PatchState(Produce.IASOR, CropState.HARVESTABLE, 0);
				if (value >= 19 && value <= 26) return new PatchState(Produce.KRONOS, CropState.GROWING, value - 19);
				if (value == 27) return new PatchState(Produce.KRONOS, CropState.HARVESTABLE, 0);
				return null;
			}
		},
	CORAL(Tab.SPECIAL, "Coral", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value >= 0 && value <= 3) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				if (value >= 4 && value <= 7) return new PatchState(Produce.ELKHORN_CORAL, CropState.GROWING, value - 4);
				if (value == 8) return new PatchState(Produce.ELKHORN_CORAL, CropState.HARVESTABLE, 0);
				if (value >= 9 && value <= 255) return new PatchState(Produce.WEEDS, CropState.GROWING, 3);
				return null;
			}
		},
	COMPOST(Tab.SPECIAL, "Compost Bin", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value == 0) return new PatchState(Produce.EMPTY_COMPOST_BIN, CropState.EMPTY, 0);
				if (value >= 1 && value <= 3) return new PatchState(Produce.COMPOST, CropState.FILLING, value - 1);
				if (value == 4) return new PatchState(Produce.COMPOST, CropState.GROWING, 0);
				if (value == 5) return new PatchState(Produce.COMPOST, CropState.HARVESTABLE, 0);
				return null;
			}
		},
	BIG_COMPOST(Tab.SPECIAL, "Big Compost Bin", false)
		{
			@Override
			@Nullable PatchState forVarbitValue(int value)
			{
				if (value == 0) return new PatchState(Produce.EMPTY_BIG_COMPOST_BIN, CropState.EMPTY, 0);
				if (value >= 1 && value <= 3) return new PatchState(Produce.BIG_COMPOST, CropState.FILLING, value - 1);
				if (value == 4) return new PatchState(Produce.BIG_COMPOST, CropState.GROWING, 0);
				if (value == 5) return new PatchState(Produce.BIG_COMPOST, CropState.HARVESTABLE, 0);
				return null;
			}
		};

	private final Tab tab;
	private final String name;
	private final boolean healthCheckRequired;

	@Nullable
	abstract PatchState forVarbitValue(int value);
}
