package com.ktimetracking.farming;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.runelite.api.gameval.ItemID;

@RequiredArgsConstructor
@Getter
public enum CompostState
{
	NONE(null, -1),
	COMPOST("Composted", ItemID.BUCKET_COMPOST),
	SUPERCOMPOST("Supercomposted", ItemID.BUCKET_SUPERCOMPOST),
	ULTRACOMPOST("Ultracomposted", ItemID.BUCKET_ULTRACOMPOST);

	private final String label;
	private final int itemID;
}
