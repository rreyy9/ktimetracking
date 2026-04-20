package com.ktimetracking.clocks;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

class TimerPanel extends ClockPanel
{
	private final JLabel timeLabel = new JLabel("00:00", SwingConstants.CENTER);

	TimerPanel(Timer timer, ClockManager clockManager)
	{
		super(timer, clockManager);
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
		Timer timer = (Timer) clock;
		long remaining = timer.getDisplayTime();
		timeLabel.setText(formatTime(remaining));
		timeLabel.setForeground(remaining == 0 ? new Color(0, 200, 83) : Color.WHITE);
	}

	@Override
	protected void saveClock()
	{
		clockManager.saveTimers();
	}

	@Override
	protected void onDelete()
	{
		clockManager.removeTimer((Timer) clock);
	}
}
