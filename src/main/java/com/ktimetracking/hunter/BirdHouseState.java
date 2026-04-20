package com.ktimetracking.hunter;

import java.awt.Color;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BirdHouseState
{
	EMPTY("Empty", new Color(120, 120, 120)),
	SEEDED("Seeded", new Color(255, 200, 0)),
	STAGE_1("Growing (Stage 1)", new Color(255, 200, 0)),
	STAGE_2("Growing (Stage 2)", new Color(255, 200, 0)),
	FINISHED("Ready!", new Color(0, 200, 83)),
	UNKNOWN("Unknown", Color.GRAY);

	private final String label;
	private final Color color;
}
