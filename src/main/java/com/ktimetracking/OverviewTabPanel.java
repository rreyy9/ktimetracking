package com.ktimetracking;

import com.ktimetracking.clocks.ClockManager;
import com.ktimetracking.farming.FarmingTracker;
import com.ktimetracking.hunter.BirdHouseTracker;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;

class OverviewTabPanel extends TabContentPanel
{
	private final ItemManager itemManager;
	private final KTimeTrackingConfig config;
	private final ClockManager clockManager;
	private final BirdHouseTracker birdHouseTracker;
	private final FarmingTracker farmingTracker;

	private final JPanel contentPanel = new JPanel();

	OverviewTabPanel(
		ItemManager itemManager,
		KTimeTrackingConfig config,
		ClockManager clockManager,
		BirdHouseTracker birdHouseTracker,
		FarmingTracker farmingTracker
	)
	{
		this.itemManager = itemManager;
		this.config = config;
		this.clockManager = clockManager;
		this.birdHouseTracker = birdHouseTracker;
		this.farmingTracker = farmingTracker;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setBorder(new EmptyBorder(8, 8, 8, 8));

		contentPanel.setLayout(new GridLayout(0, 1, 0, 4));
		contentPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
		add(contentPanel, BorderLayout.NORTH);
	}

	@Override
	public int getUpdateInterval()
	{
		return 5; // every 1 second (5 * 200ms)
	}

	@Override
	public void update()
	{
		contentPanel.removeAll();

		List<OverviewItemPanel> items = new ArrayList<>();
		long now = Instant.now().getEpochSecond();

		// Bird houses
		SummaryState birdHouseState = birdHouseTracker.getSummary();
		long birdHouseTime = birdHouseTracker.getCompletionTime();
		items.add(new OverviewItemPanel(itemManager, config, Tab.BIRD_HOUSE, birdHouseState, birdHouseTime));

		// Farming tabs
		for (Tab tab : Tab.FARMING_TABS)
		{
			SummaryState state = farmingTracker.getSummary(tab);
			long completionTime = farmingTracker.getCompletionTime(tab);
			items.add(new OverviewItemPanel(itemManager, config, tab, state, completionTime));
		}

		// Sort
		Comparator<OverviewItemPanel> comparator;
		switch (config.sortOrder())
		{
			case ALPHABETICAL:
				comparator = Comparator.comparing(p -> p.getTab().getName());
				break;
			case LAST_READY:
				comparator = Comparator.comparingLong(OverviewItemPanel::getCompletionTime).reversed();
				break;
			case NEXT_READY:
			default:
				comparator = Comparator.comparingInt((OverviewItemPanel p) -> p.getState().getPriority()).reversed()
					.thenComparingLong(OverviewItemPanel::getCompletionTime);
				break;
		}

		items.sort(comparator);
		items.forEach(contentPanel::add);

		contentPanel.revalidate();
		contentPanel.repaint();
	}
}
