package com.ktimetracking;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum SortOrder
{
	NEXT_READY("Next ready"),
	LAST_READY("Last ready"),
	ALPHABETICAL("Alphabetical");

	private final String name;

	@Override
	public String toString()
	{
		return name;
	}
}
