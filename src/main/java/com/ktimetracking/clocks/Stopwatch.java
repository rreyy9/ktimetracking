package com.ktimetracking.clocks;

public class Stopwatch extends Clock
{
	// seconds accumulated before the current run (for pause/resume)
	private long accumulated;

	Stopwatch(String name)
	{
		super(name);
		this.accumulated = 0;
	}

	@Override
	public void pause()
	{
		if (isActive())
		{
			accumulated += now() - getStartTime();
		}
		super.pause();
	}

	@Override
	public void reset()
	{
		super.reset();
		accumulated = 0;
	}

	/**
	 * Returns elapsed seconds.
	 */
	@Override
	public long getDisplayTime()
	{
		return accumulated + (isActive() ? now() - getStartTime() : 0);
	}
}
