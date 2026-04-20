package com.ktimetracking.farming;

import com.ktimetracking.KTimeTrackingConfig;
import com.ktimetracking.TabContentPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;

public class FarmingNextTickPanel extends TabContentPanel
{
	private final FarmingTracker farmingTracker;
	private final CompostTracker compostTracker;
	private final PaymentTracker paymentTracker;
	private final ItemManager itemManager;
	private final ConfigManager configManager;
	private final KTimeTrackingConfig config;
	private final Set<FarmingPatch> patches;
	private final FarmingContractManager contractManager;

	private final JPanel listPanel = new JPanel();
	private final List<FarmingPatchPanel> patchPanels = new ArrayList<>();

	public FarmingNextTickPanel(
		FarmingTracker farmingTracker,
		CompostTracker compostTracker,
		PaymentTracker paymentTracker,
		ItemManager itemManager,
		ConfigManager configManager,
		KTimeTrackingConfig config,
		Set<FarmingPatch> patches,
		FarmingContractManager contractManager
	)
	{
		this.farmingTracker = farmingTracker;
		this.compostTracker = compostTracker;
		this.paymentTracker = paymentTracker;
		this.itemManager = itemManager;
		this.configManager = configManager;
		this.config = config;
		this.patches = patches;
		this.contractManager = contractManager;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		listPanel.setLayout(new GridLayout(0, 1, 0, 4));
		listPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);

		if (patches != null)
		{
			for (FarmingPatch patch : patches)
			{
				FarmingPatchPanel pp = new FarmingPatchPanel(patch, itemManager, config);
				patchPanels.add(pp);
				listPanel.add(pp);
			}
		}

		add(listPanel, BorderLayout.NORTH);
		update();
	}

	@Override
	public int getUpdateInterval()
	{
		return 50; // 10 seconds
	}

	@Override
	public void update()
	{
		long now = Instant.now().getEpochSecond();

		for (FarmingPatchPanel pp : patchPanels)
		{
			FarmingPatch patch = pp.getPatch();
			PatchPrediction prediction = farmingTracker.predictPatch(patch);
			CompostState compost = compostTracker.getCompostState(patch);
			boolean protected_ = paymentTracker.getProtectedState(patch);

			pp.update(prediction, compost, protected_, now, config.timeFormatMode());
		}
	}
}
