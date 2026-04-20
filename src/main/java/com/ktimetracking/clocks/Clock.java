package com.ktimetracking.clocks;

import lombok.Getter;
import lombok.Setter;

public abstract class Clock
{
	@Getter
	@Setter
	private String name;

	@Getter
	private boolean active;

	// unix epoch seconds when this clock was started/last resumed
	@Getter
	protected long startTime;

	// unix epoch seconds when this clock was paused (0 if running)
	@Getter
	protected long pauseTime;

	Clock(String name)
	{
		this.name = name;
		this.active = false;
		this.startTime = 0;
		this.pauseTime = 0;
	}

	public void start()
	{
		active = true;
		startTime = now();
		pauseTime = 0;
	}

	public void pause()
	{
		if (active)
		{
			active = false;
			pauseTime = now();
		}
	}

	public void reset()
	{
		active = false;
		startTime = 0;
		pauseTime = 0;
	}

	/**
	 * Returns the number of seconds this clock should display.
	 */
	public abstract long getDisplayTime();

	protected long now()
	{
		return System.currentTimeMillis() / 1000L;
	}
}
