package com.ktimetracking.clocks;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.Duration;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import lombok.Getter;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.components.FlatTextField;
import net.runelite.client.util.SwingUtil;

abstract class ClockPanel extends JPanel
{
	private static final Border NAME_BOTTOM_BORDER = new CompoundBorder(
		BorderFactory.createMatteBorder(0, 0, 1, 0, ColorScheme.DARK_GRAY_COLOR),
		BorderFactory.createLineBorder(ColorScheme.DARKER_GRAY_COLOR));

	private static final Color ACTIVE_CLOCK_COLOR = ColorScheme.LIGHT_GRAY_COLOR.brighter();
	private static final Color INACTIVE_CLOCK_COLOR = ColorScheme.LIGHT_GRAY_COLOR.darker();

	@Getter
	protected final Clock clock;
	protected final ClockManager clockManager;

	private final FlatTextField nameInput;
	protected final JButton startStopButton;
	protected final JButton resetButton;
	protected final JButton deleteButton;

	ClockPanel(Clock clock, ClockManager clockManager)
	{
		this.clock = clock;
		this.clockManager = clockManager;

		setLayout(new BorderLayout(0, 4));
		setBackground(ColorScheme.DARKER_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		// Name row
		nameInput = new FlatTextField();
		nameInput.setText(clock.getName());
		nameInput.setBorder(NAME_BOTTOM_BORDER);
		nameInput.setBackground(ColorScheme.DARKER_GRAY_COLOR);
		nameInput.setHoverBackgroundColor(ColorScheme.DARK_GRAY_COLOR);
		nameInput.addFocusListener(new FocusListener()
		{
			@Override
			public void focusLost(FocusEvent e)
			{
				String text = nameInput.getText().trim();
				if (!text.isEmpty())
				{
					clock.setName(text);
					saveClock();
				}
			}

			@Override
			public void focusGained(FocusEvent e)
			{
			}
		});
		add(nameInput, BorderLayout.NORTH);

		// Center — time display (subclass fills this)
		add(buildTimeDisplay(), BorderLayout.CENTER);

		// Button row
		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
		buttons.setBackground(ColorScheme.DARKER_GRAY_COLOR);

		startStopButton = new JButton("Start");
		startStopButton.setFocusPainted(false);
		startStopButton.setPreferredSize(new Dimension(55, 20));
		startStopButton.addActionListener(e -> onStartStop());
		buttons.add(startStopButton);

		resetButton = new JButton("Reset");
		resetButton.setFocusPainted(false);
		resetButton.setPreferredSize(new Dimension(55, 20));
		resetButton.addActionListener(e -> onReset());
		buttons.add(resetButton);

		deleteButton = new JButton("Delete");
		deleteButton.setFocusPainted(false);
		deleteButton.setPreferredSize(new Dimension(55, 20));
		deleteButton.addActionListener(e -> onDelete());
		buttons.add(deleteButton);

		add(buttons, BorderLayout.SOUTH);

		updateButtons();
	}

	/** Build the center time display widget — subclass-specific. */
	protected abstract JPanel buildTimeDisplay();

	/** Called when name or state changes — subclass updates its display label. */
	public abstract void updateDisplay();

	/** Persist the clock state via ClockManager. */
	protected abstract void saveClock();

	/** Delete this clock from its manager. */
	protected abstract void onDelete();

	protected void onStartStop()
	{
		if (clock.isActive())
		{
			clock.pause();
		}
		else
		{
			clock.start();
		}
		saveClock();
		updateButtons();
	}

	protected void onReset()
	{
		clock.reset();
		saveClock();
		updateButtons();
		updateDisplay();
	}

	protected void updateButtons()
	{
		startStopButton.setText(clock.isActive() ? "Pause" : "Start");
	}

	/** Format seconds as HH:MM:SS or MM:SS. */
	protected static String formatTime(long seconds)
	{
		long h = seconds / 3600;
		long m = (seconds % 3600) / 60;
		long s = seconds % 60;
		if (h > 0)
		{
			return String.format("%d:%02d:%02d", h, m, s);
		}
		return String.format("%02d:%02d", m, s);
	}
}
