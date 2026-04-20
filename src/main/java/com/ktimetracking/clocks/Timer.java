package com.ktimetracking.clocks;

import lombok.Getter;
import lombok.Setter;

public class Timer extends Clock
{
	@Getter
	@Setter
	private long duration; // total countdown seconds

	// seconds already elapsed before the current start (for pause/resume)
	private long elapsed;

	Timer(String name, long durationSeconds)
	{
		super(name);
		this.duration = durationSeconds;
		this.elapsed = 0;
	}

	@Override
	public void start()
	{
		super.start();
	}

	@Override
	public void pause()
	{
		if (isActive())
		{
			elapsed += now() - getStartTime();
		}
		super.pause();
	}

	@Override
	public void reset()
	{
		super.reset();
		elapsed = 0;
	}

	/**
	 * Returns remaining seconds (clamped to 0).
	 */
	@Override
	public long getDisplayTime()
	{
		long used = elapsed + (isActive() ? now() - getStartTime() : 0);
		return Math.max(0, duration - used);
	}
}
