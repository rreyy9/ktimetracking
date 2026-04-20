package com.ktimetracking;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum SummaryState
{
	UNKNOWN("Unknown", 0),
	EMPTY("Empty", 1),
	IN_PROGRESS("In Progress", 2),
	COMPLETED("Completed", 3),
	OCCUPIED("Occupied", 4);

	private final String name;
	private final int priority;
}
