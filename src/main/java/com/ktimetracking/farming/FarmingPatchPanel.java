package com.ktimetracking.farming;

import com.ktimetracking.TabContentPanel;
import com.ktimetracking.TimeFormatMode;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import lombok.Getter;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;
import net.runelite.client.util.AsyncBufferedImage;

class FarmingPatchPanel extends JPanel
{
	@Getter
	private final FarmingPatch patch;

	private final JLabel iconLabel = new JLabel();
	private final JLabel nameLabel = new JLabel();
	private final JLabel statusLabel = new JLabel("", SwingConstants.RIGHT);
	private final JLabel timeLabel = new JLabel("", SwingConstants.RIGHT);
	private final ItemManager itemManager;

	FarmingPatchPanel(FarmingPatch patch, ItemManager itemManager, Object config)
	{
		this.patch = patch;
		this.itemManager = itemManager;

		setLayout(new BorderLayout(6, 0));
		setBackground(ColorScheme.DARKER_GRAY_COLOR);
		setBorder(new EmptyBorder(5, 8, 5, 8));

		iconLabel.setPreferredSize(new Dimension(24, 24));
		add(iconLabel, BorderLayout.WEST);

		String displayName = patch.getRegion().getName()
			+ (patch.getName().isEmpty() ? "" : " (" + patch.getName() + ")");
		nameLabel.setText(displayName);
		nameLabel.setFont(FontManager.getRunescapeSmallFont());
		nameLabel.setForeground(Color.WHITE);
		add(nameLabel, BorderLayout.CENTER);

		JPanel right = new JPanel(new BorderLayout());
		right.setBackground(ColorScheme.DARKER_GRAY_COLOR);
		statusLabel.setFont(FontManager.getRunescapeSmallFont());
		timeLabel.setFont(FontManager.getRunescapeSmallFont());
		timeLabel.setForeground(Color.GRAY);
		right.add(statusLabel, BorderLayout.NORTH);
		right.add(timeLabel, BorderLayout.SOUTH);
		add(right, BorderLayout.EAST);
	}

	void update(PatchPrediction prediction, CompostState compost, boolean protected_, long now, TimeFormatMode mode)
	{
		if (prediction == null)
		{
			iconLabel.setIcon(null);
			statusLabel.setText("Unknown");
			statusLabel.setForeground(Color.GRAY);
			timeLabel.setText("");
			return;
		}

		// Icon
		AsyncBufferedImage img = itemManager.getImage(prediction.getProduce().getItemID());
		img.onLoaded(() ->
		{
			BufferedImage sub = img.getSubimage(0, 0, Math.min(32, img.getWidth()), Math.min(32, img.getHeight()));
			iconLabel.setIcon(new ImageIcon(sub.getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH)));
		});

		// Status
		switch (prediction.getCropState())
		{
			case HARVESTABLE:
				statusLabel.setText("Ready");
				statusLabel.setForeground(new Color(0, 200, 83));
				timeLabel.setText("");
				break;
			case GROWING:
				long remaining = prediction.getDoneEstimate() - now;
				if (remaining <= 0)
				{
					statusLabel.setText("Ready");
					statusLabel.setForeground(new Color(0, 200, 83));
					timeLabel.setText("");
				}
				else
				{
					statusLabel.setText(prediction.getProduce().getName());
					statusLabel.setForeground(Color.WHITE);
					timeLabel.setText(TabContentPanel.getFormattedEstimate(remaining, mode));
				}
				break;
			case DISEASED:
				statusLabel.setText("Diseased");
				statusLabel.setForeground(CropState.DISEASED.getColor());
				timeLabel.setText("");
				break;
			case DEAD:
				statusLabel.setText("Dead");
				statusLabel.setForeground(CropState.DEAD.getColor());
				timeLabel.setText("");
				break;
			case EMPTY:
				statusLabel.setText("Empty");
				statusLabel.setForeground(Color.GRAY);
				timeLabel.setText("");
				break;
			case FILLING:
				statusLabel.setText("Filling");
				statusLabel.setForeground(Color.LIGHT_GRAY);
				timeLabel.setText("");
				break;
			default:
				statusLabel.setText("Unknown");
				statusLabel.setForeground(Color.GRAY);
				timeLabel.setText("");
		}
	}
}
