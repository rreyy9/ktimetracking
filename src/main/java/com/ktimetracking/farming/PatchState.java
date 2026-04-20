package com.ktimetracking.farming;

import lombok.Value;

@Value
public class PatchState
{
	Produce produce;
	CropState cropState;
	int stage;
}
