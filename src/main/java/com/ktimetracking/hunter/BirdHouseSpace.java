package com.ktimetracking.hunter;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.runelite.api.annotations.Varp;
import net.runelite.api.gameval.VarPlayerID;

@AllArgsConstructor
@Getter
public enum BirdHouseSpace
{
	MEADOW_NORTH("Mushroom Meadow (North)", VarPlayerID.BIRDHOUSE_TRANSMIT_A),
	MEADOW_SOUTH("Mushroom Meadow (South)", VarPlayerID.BIRDHOUSE_TRANSMIT_B),
	VALLEY_NORTH("Verdant Valley (Northeast)", VarPlayerID.BIRDHOUSE_TRANSMIT_C),
	VALLEY_SOUTH("Verdant Valley (Southwest)", VarPlayerID.BIRDHOUSE_TRANSMIT_D);

	private final String name;
	@Varp
	private final int varp;
}
