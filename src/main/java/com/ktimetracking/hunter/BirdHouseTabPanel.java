package com.ktimetracking.hunter;

import com.ktimetracking.KTimeTrackingConfig;
import com.ktimetracking.TabContentPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.time.Instant;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

public class BirdHouseTabPanel extends TabContentPanel
{
	private static final Color DONE_COLOR = new Color(0, 200, 83);

	private final ConfigManager configManager;
	private final BirdHouseTracker birdHouseTracker;
	private final KTimeTrackingConfig config;

	// One row per space
	private final JLabel[] statusLabels = new JLabel[BirdHouseSpace.values().length];
	private final JLabel[] timeLabels = new JLabel[BirdHouseSpace.values().length];

	public BirdHouseTabPanel(
		ConfigManager configManager,
		ItemManager itemManager,
		BirdHouseTracker birdHouseTracker,
		KTimeTrackingConfig config
	)
	{
		this.configManager = configManager;
		this.birdHouseTracker = birdHouseTracker;
		this.config = config;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		JPanel listPanel = new JPanel(new GridLayout(0, 1, 0, 4));
		listPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);

		BirdHouseSpace[] spaces = BirdHouseSpace.values();
		for (int i = 0; i < spaces.length; i++)
		{
			JPanel row = new JPanel(new BorderLayout(8, 0));
			row.setBackground(ColorScheme.DARKER_GRAY_COLOR);
			row.setBorder(new EmptyBorder(6, 8, 6, 8));

			JLabel nameLabel = new JLabel(spaces[i].getName());
			nameLabel.setFont(FontManager.getRunescapeSmallFont());
			nameLabel.setForeground(Color.WHITE);
			row.add(nameLabel, BorderLayout.WEST);

			JPanel rightPanel = new JPanel(new GridLayout(2, 1));
			rightPanel.setBackground(ColorScheme.DARKER_GRAY_COLOR);

			statusLabels[i] = new JLabel("Unknown", SwingConstants.RIGHT);
			statusLabels[i].setFont(FontManager.getRunescapeSmallFont());
			statusLabels[i].setForeground(Color.GRAY);
			rightPanel.add(statusLabels[i]);

			timeLabels[i] = new JLabel("", SwingConstants.RIGHT);
			timeLabels[i].setFont(FontManager.getRunescapeSmallFont());
			timeLabels[i].setForeground(Color.GRAY);
			rightPanel.add(timeLabels[i]);

			row.add(rightPanel, BorderLayout.EAST);
			listPanel.add(row);
		}

		add(listPanel, BorderLayout.NORTH);
		update();
	}

	@Override
	public int getUpdateInterval()
	{
		return 50; // every 10 seconds
	}

	@Override
	public void update()
	{
		long now = Instant.now().getEpochSecond();
		BirdHouseSpace[] spaces = BirdHouseSpace.values();

		for (int i = 0; i < spaces.length; i++)
		{
			BirdHouseData data = birdHouseTracker.getBirdHouseData().get(spaces[i]);

			if (data == null)
			{
				statusLabels[i].setText("Unknown");
				statusLabels[i].setForeground(Color.GRAY);
				timeLabels[i].setText("");
				continue;
			}

			int varp = data.getVarp();

			if (varp == 0)
			{
				// empty slot
				statusLabels[i].setText("Empty");
				statusLabels[i].setForeground(Color.GRAY);
				timeLabels[i].setText("");
			}
			else if (varp % 3 == 0)
			{
				// seeded — check time
				long remaining = (data.getTimestamp() + BirdHouseTracker.BIRD_HOUSE_DURATION) - now;
				if (remaining <= 0)
				{
					statusLabels[i].setText("Ready!");
					statusLabels[i].setForeground(DONE_COLOR);
					timeLabels[i].setText("");
				}
				else
				{
					statusLabels[i].setText("Seeded");
					statusLabels[i].setForeground(Color.YELLOW);
					timeLabels[i].setText(getFormattedEstimate(remaining, config.timeFormatMode()));
					timeLabels[i].setForeground(Color.GRAY);
				}
			}
			else
			{
				// built but not seeded
				statusLabels[i].setText("Built");
				statusLabels[i].setForeground(Color.LIGHT_GRAY);
				timeLabels[i].setText("");
			}
		}
	}
}
