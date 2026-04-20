package com.ktimetracking;

import com.ktimetracking.farming.FarmingTracker;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

class TimeOffsetPanel extends TabContentPanel
{
	private final FarmingTracker farmingTracker;
	private final KTimeTrackingConfig config;
	private final ConfigManager configManager;

	private final JLabel offsetLabel = new JLabel();
	private final JLabel precisionLabel = new JLabel();

	TimeOffsetPanel(FarmingTracker farmingTracker, KTimeTrackingConfig config, ConfigManager configManager)
	{
		this.farmingTracker = farmingTracker;
		this.config = config;
		this.configManager = configManager;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		JPanel content = new JPanel(new GridLayout(0, 1, 0, 6));
		content.setBackground(ColorScheme.DARK_GRAY_COLOR);

		JLabel title = new JLabel("Farming Tick Offset");
		title.setFont(FontManager.getRunescapeBoldFont());
		title.setForeground(java.awt.Color.WHITE);
		content.add(title);

		JLabel desc = new JLabel("<html>The farming tick offset is calibrated automatically when you visit a farming patch. Walk to a patch to calibrate.</html>");
		desc.setFont(FontManager.getRunescapeSmallFont());
		desc.setForeground(java.awt.Color.LIGHT_GRAY);
		content.add(desc);

		offsetLabel.setFont(FontManager.getRunescapeSmallFont());
		offsetLabel.setForeground(java.awt.Color.WHITE);
		content.add(offsetLabel);

		precisionLabel.setFont(FontManager.getRunescapeSmallFont());
		precisionLabel.setForeground(java.awt.Color.LIGHT_GRAY);
		content.add(precisionLabel);

		add(content, BorderLayout.NORTH);
		update();
	}

	@Override
	public int getUpdateInterval()
	{
		return 25; // every 5 seconds
	}

	@Override
	public void update()
	{
		String profileKey = configManager.getRSProfileKey();
		if (profileKey == null)
		{
			offsetLabel.setText("Offset: Not logged in");
			precisionLabel.setText("Precision: N/A");
			return;
		}

		Integer offsetMins = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profileKey, KTimeTrackingConfig.FARM_TICK_OFFSET, int.class);
		Integer precisionMins = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, profileKey, KTimeTrackingConfig.FARM_TICK_OFFSET_PRECISION, int.class);

		if (offsetMins == null)
		{
			offsetLabel.setText("Offset: Not yet calibrated");
			precisionLabel.setText("Walk to a farming patch to calibrate.");
		}
		else
		{
			offsetLabel.setText("Offset: " + offsetMins + " min");
			precisionLabel.setText("Precision: ±" + (precisionMins == null ? "?" : precisionMins) + " min");
		}
	}
}
