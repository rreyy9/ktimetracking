package com.ktimetracking;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.ktimetracking.clocks.ClockManager;
import com.ktimetracking.farming.FarmingContractManager;
import com.ktimetracking.farming.FarmingNextTickPanel;
import com.ktimetracking.farming.FarmingTracker;
import com.ktimetracking.hunter.BirdHouseTracker;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.PluginPanel;
import net.runelite.client.ui.components.materialtabs.MaterialTab;
import net.runelite.client.ui.components.materialtabs.MaterialTabGroup;
import net.runelite.client.util.AsyncBufferedImage;

class KTimeTrackingPanel extends PluginPanel
{
	private final ItemManager itemManager;
	private final KTimeTrackingConfig config;

	private final JPanel tabsPanel = new JPanel();
	private final MaterialTabGroup tabGroup = new MaterialTabGroup(tabsPanel);
	private final Map<Tab, MaterialTab> uiTabs = new HashMap<>();

	private boolean active;
	private TabContentPanel activeTabPanel;

	@Inject
	private KTimeTrackingPanel(
		ItemManager itemManager,
		KTimeTrackingConfig config,
		ConfigManager configManager,
		ClockManager clockManager,
		BirdHouseTracker birdHouseTracker,
		FarmingTracker farmingTracker,
		FarmingContractManager farmingContractManager,
		@Named("runelite.version") String runeliteVersion
	)
	{
		super(false);
		this.itemManager = itemManager;
		this.config = config;

		setLayout(new BorderLayout());
		setBackground(ColorScheme.DARK_GRAY_COLOR);

		// Tab header
		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(ColorScheme.DARKER_GRAY_COLOR);
		header.setBorder(new EmptyBorder(5, 0, 0, 0));
		header.add(tabGroup, BorderLayout.CENTER);
		add(header, BorderLayout.NORTH);

		// Tab content area
		tabsPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);
		add(tabsPanel, BorderLayout.CENTER);

		// Overview tab
		OverviewTabPanel overviewPanel = new OverviewTabPanel(itemManager, config, clockManager, birdHouseTracker, farmingTracker);
		addTab(Tab.OVERVIEW, overviewPanel);

		// Clock tab
		addTab(Tab.CLOCK, clockManager.getClockTabPanel());

		// Bird house tab
		addTab(Tab.BIRD_HOUSE, birdHouseTracker.createTabPanel());

		// Farming tabs
		for (Tab tab : Tab.FARMING_TABS)
		{
			FarmingNextTickPanel farmingTabPanel = farmingTracker.createTabPanel(tab, farmingContractManager);
			addTab(tab, farmingTabPanel);
		}

		// Time offset tab
		addTab(Tab.TIME_OFFSET, new TimeOffsetPanel(farmingTracker, config, configManager));
	}

	private void addTab(Tab tab, TabContentPanel tabContentPanel)
	{
		JScrollPane scroller = new JScrollPane(tabContentPanel);
		scroller.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scroller.getVerticalScrollBar().setPreferredSize(new Dimension(12, 0));
		scroller.getVerticalScrollBar().setBorder(new EmptyBorder(0, 5, 0, 0));
		scroller.setBackground(ColorScheme.DARK_GRAY_COLOR);

		MaterialTab materialTab = new MaterialTab(new ImageIcon(), tabGroup, scroller);
		materialTab.setPreferredSize(new Dimension(30, 27));
		materialTab.setName(tab.getName());
		materialTab.setToolTipText(tab.getName());

		AsyncBufferedImage icon = itemManager.getImage(tab.getItemID());
		icon.onLoaded(() ->
		{
			BufferedImage subIcon = icon.getSubimage(0, 0, 32, 32);
			materialTab.setIcon(new ImageIcon(subIcon.getScaledInstance(24, 24, Image.SCALE_SMOOTH)));
		});

		materialTab.setOnSelectEvent(() ->
		{
			config.setActiveTab(tab);
			activeTabPanel = tabContentPanel;
			tabContentPanel.update();
			return true;
		});

		uiTabs.put(tab, materialTab);
		tabGroup.addTab(materialTab);

		if (config.activeTab() == tab)
		{
			tabGroup.select(materialTab);
		}
	}

	void switchTab(Tab tab)
	{
		tabGroup.select(uiTabs.get(tab));
	}

	int getUpdateInterval()
	{
		return activeTabPanel == null ? Integer.MAX_VALUE : activeTabPanel.getUpdateInterval();
	}

	void update()
	{
		if (!active || activeTabPanel == null)
		{
			return;
		}
		SwingUtilities.invokeLater(activeTabPanel::update);
	}

	@Override
	public void onActivate()
	{
		active = true;
		update();
	}

	@Override
	public void onDeactivate()
	{
		active = false;
	}
}
