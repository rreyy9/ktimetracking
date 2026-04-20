package com.ktimetracking.farming;

import lombok.Value;

@Value
public class PatchPrediction
{
	Produce produce;
	CropState cropState;
	int stage;
	int stages;
	long doneEstimate; // unix epoch seconds, or -1 if unknown
}
