package com.ktimetracking;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.time.Instant;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import lombok.Getter;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;
import net.runelite.client.util.AsyncBufferedImage;

class OverviewItemPanel extends JPanel
{
	@Getter
	private final Tab tab;
	@Getter
	private final SummaryState state;
	@Getter
	private final long completionTime;

	OverviewItemPanel(ItemManager itemManager, KTimeTrackingConfig config, Tab tab, SummaryState state, long completionTime)
	{
		this.tab = tab;
		this.state = state;
		this.completionTime = completionTime;

		setLayout(new BorderLayout(8, 0));
		setBackground(ColorScheme.DARKER_GRAY_COLOR);
		setBorder(new EmptyBorder(6, 8, 6, 8));
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		// Icon
		JLabel iconLabel = new JLabel();
		iconLabel.setPreferredSize(new Dimension(24, 24));
		AsyncBufferedImage icon = itemManager.getImage(tab.getItemID());
		icon.onLoaded(() ->
		{
			BufferedImage scaled = icon.getSubimage(0, 0, Math.min(32, icon.getWidth()), Math.min(32, icon.getHeight()));
			iconLabel.setIcon(new ImageIcon(scaled.getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH)));
		});
		add(iconLabel, BorderLayout.WEST);

		// Name
		JLabel nameLabel = new JLabel(tab.getName());
		nameLabel.setFont(FontManager.getRunescapeSmallFont());
		nameLabel.setForeground(Color.WHITE);
		add(nameLabel, BorderLayout.CENTER);

		// Status
		JLabel statusLabel = new JLabel(getStatusText(config, state, completionTime));
		statusLabel.setFont(FontManager.getRunescapeSmallFont());
		statusLabel.setForeground(getStatusColor(state));
		statusLabel.setHorizontalAlignment(JLabel.RIGHT);
		add(statusLabel, BorderLayout.EAST);
	}

	private static String getStatusText(KTimeTrackingConfig config, SummaryState state, long completionTime)
	{
		switch (state)
		{
			case COMPLETED:
				return "Ready";
			case IN_PROGRESS:
				long secondsLeft = completionTime - Instant.now().getEpochSecond();
				return TabContentPanel.getFormattedEstimate(secondsLeft, config.timeFormatMode());
			case EMPTY:
				return "Empty";
			case OCCUPIED:
				return "Occupied";
			case UNKNOWN:
			default:
				return "Unknown";
		}
	}

	private static Color getStatusColor(SummaryState state)
	{
		switch (state)
		{
			case COMPLETED:
				return new Color(0, 200, 83);
			case IN_PROGRESS:
				return Color.YELLOW;
			case EMPTY:
				return Color.GRAY;
			case OCCUPIED:
			case UNKNOWN:
			default:
				return Color.GRAY;
		}
	}
}
