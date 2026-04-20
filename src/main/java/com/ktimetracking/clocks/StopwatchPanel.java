package com.ktimetracking.clocks;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

class StopwatchPanel extends ClockPanel
{
	private final JLabel timeLabel = new JLabel("00:00", SwingConstants.CENTER);

	StopwatchPanel(Stopwatch stopwatch, ClockManager clockManager)
	{
		super(stopwatch, clockManager);
		updateDisplay();
	}

	@Override
	protected JPanel buildTimeDisplay()
	{
		JPanel panel = new JPanel(new BorderLayout());
		panel.setBackground(ColorScheme.DARKER_GRAY_COLOR);

		timeLabel.setFont(FontManager.getRunescapeBoldFont());
		timeLabel.setForeground(Color.WHITE);
		timeLabel.setPreferredSize(new Dimension(0, 30));
		panel.add(timeLabel, BorderLayout.CENTER);

		return panel;
	}

	@Override
	public void updateDisplay()
	{
		timeLabel.setText(formatTime(clock.getDisplayTime()));
	}

	@Override
	protected void saveClock()
	{
		clockManager.saveStopwatches();
	}

	@Override
	protected void onDelete()
	{
		clockManager.removeStopwatch((Stopwatch) clock);
	}
}
