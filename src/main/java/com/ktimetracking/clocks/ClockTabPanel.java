package com.ktimetracking.clocks;

import com.ktimetracking.TabContentPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

public class ClockTabPanel extends TabContentPanel
{
	private final ClockManager clockManager;

	private final JPanel timersSection = new JPanel();
	private final JPanel stopwatchesSection = new JPanel();

	private final List<TimerPanel> timerPanels = new ArrayList<>();
	private final List<StopwatchPanel> stopwatchPanels = new ArrayList<>();

	ClockTabPanel(ClockManager clockManager)
	{
		this.clockManager = clockManager;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		JPanel content = new JPanel();
		content.setLayout(new BorderLayout(0, 10));
		content.setBackground(ColorScheme.DARK_GRAY_COLOR);

		content.add(buildSection("Timers", timersSection, () -> clockManager.addTimer()), BorderLayout.NORTH);

		JPanel lower = new JPanel(new BorderLayout());
		lower.setBackground(ColorScheme.DARK_GRAY_COLOR);
		lower.add(buildSection("Stopwatches", stopwatchesSection, () -> clockManager.addStopwatch()), BorderLayout.NORTH);
		content.add(lower, BorderLayout.CENTER);

		add(content, BorderLayout.NORTH);
	}

	private JPanel buildSection(String title, JPanel listPanel, Runnable addAction)
	{
		JPanel wrapper = new JPanel(new BorderLayout(0, 6));
		wrapper.setBackground(ColorScheme.DARK_GRAY_COLOR);

		// Header row
		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(ColorScheme.DARK_GRAY_COLOR);

		JLabel titleLabel = new JLabel(title);
		titleLabel.setFont(FontManager.getRunescapeBoldFont());
		titleLabel.setForeground(java.awt.Color.WHITE);
		header.add(titleLabel, BorderLayout.WEST);

		JButton addBtn = new JButton("+ Add");
		addBtn.setFocusPainted(false);
		addBtn.addActionListener(e -> addAction.run());
		header.add(addBtn, BorderLayout.EAST);

		wrapper.add(header, BorderLayout.NORTH);

		listPanel.setLayout(new GridLayout(0, 1, 0, 4));
		listPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
		wrapper.add(listPanel, BorderLayout.CENTER);

		return wrapper;
	}

	/** Rebuild all clock panels from scratch — called after add/remove. */
	public void rebuild()
	{
		timersSection.removeAll();
		timerPanels.clear();
		for (Timer t : clockManager.getTimers())
		{
			TimerPanel p = new TimerPanel(t, clockManager);
			timerPanels.add(p);
			timersSection.add(p);
		}

		stopwatchesSection.removeAll();
		stopwatchPanels.clear();
		for (Stopwatch s : clockManager.getStopwatches())
		{
			StopwatchPanel p = new StopwatchPanel(s, clockManager);
			stopwatchPanels.add(p);
			stopwatchesSection.add(p);
		}

		revalidate();
		repaint();
	}

	@Override
	public int getUpdateInterval()
	{
		// update every 200ms when any clock is active
		boolean anyActive = clockManager.getActiveTimerCount() > 0 || clockManager.getActiveStopwatchCount() > 0;
		return anyActive ? 1 : 25;
	}

	@Override
	public void update()
	{
		for (TimerPanel p : timerPanels)
		{
			p.updateDisplay();
		}
		for (StopwatchPanel p : stopwatchPanels)
		{
			p.updateDisplay();
		}
	}
}
