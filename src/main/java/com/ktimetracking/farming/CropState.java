package com.ktimetracking.farming;

import java.awt.Color;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.runelite.client.ui.ColorScheme;

@RequiredArgsConstructor
@Getter
public enum CropState
{
	HARVESTABLE(ColorScheme.PROGRESS_COMPLETE_COLOR),
	GROWING(ColorScheme.PROGRESS_COMPLETE_COLOR),
	DISEASED(ColorScheme.PROGRESS_INPROGRESS_COLOR),
	DEAD(ColorScheme.PROGRESS_ERROR_COLOR),
	EMPTY(ColorScheme.MEDIUM_GRAY_COLOR),
	FILLING(ColorScheme.PROGRESS_INPROGRESS_COLOR);

	private final Color color;
}
