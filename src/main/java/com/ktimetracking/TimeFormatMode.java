package com.ktimetracking;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TimeFormatMode
{
	RELATIVE("Relative (e.g. \"in 2h 5m\")"),
	ABSOLUTE_12H("Absolute 12h (e.g. \"at 4:30 PM\")"),
	ABSOLUTE_24H("Absolute 24h (e.g. \"at 16:30\")");

	private final String name;

	@Override
	public String toString()
	{
		return name;
	}
}
