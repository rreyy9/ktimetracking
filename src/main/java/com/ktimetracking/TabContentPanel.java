package com.ktimetracking;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import javax.swing.JPanel;

public abstract class TabContentPanel extends JPanel
{
	private static final DateTimeFormatter TIME_FORMAT_12H = DateTimeFormatter.ofPattern("h:mm a");
	private static final DateTimeFormatter TIME_FORMAT_24H = DateTimeFormatter.ofPattern("H:mm");

	/**
	 * Returns update interval in units of 200ms.
	 * Return Integer.MAX_VALUE to disable ticking.
	 */
	public abstract int getUpdateInterval();

	/**
	 * Called by the panel tick loop to refresh displayed data.
	 */
	public abstract void update();

	/**
	 * Formats a future unix timestamp as a human-readable estimate string,
	 * based on the user's configured time format mode.
	 */
	public static String getFormattedEstimate(long secondsUntil, TimeFormatMode mode)
	{
		if (secondsUntil <= 0)
		{
			return "Ready";
		}

		switch (mode)
		{
			case RELATIVE:
				return formatRelative(secondsUntil);
			case ABSOLUTE_12H:
				return "at " + formatAbsolute(secondsUntil, TIME_FORMAT_12H);
			case ABSOLUTE_24H:
			default:
				return "at " + formatAbsolute(secondsUntil, TIME_FORMAT_24H);
		}
	}

	private static String formatRelative(long seconds)
	{
		long hours = seconds / 3600;
		long minutes = (seconds % 3600) / 60;
		long secs = seconds % 60;

		if (hours > 0)
		{
			return String.format("in %dh %02dm", hours, minutes);
		}
		else if (minutes > 0)
		{
			return String.format("in %dm %02ds", minutes, secs);
		}
		else
		{
			return String.format("in %ds", secs);
		}
	}

	private static String formatAbsolute(long secondsUntil, DateTimeFormatter formatter)
	{
		LocalDateTime target = LocalDateTime.ofInstant(
			Instant.now().plusSeconds(secondsUntil),
			ZoneId.systemDefault()
		);
		return target.format(formatter);
	}
}
