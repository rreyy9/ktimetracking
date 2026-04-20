package com.ktimetracking;

import com.google.inject.Inject;
import com.google.inject.Provides;
import com.ktimetracking.farming.CompostTracker;
import com.ktimetracking.farming.FarmingContractManager;
import com.ktimetracking.farming.FarmingTracker;
import com.ktimetracking.farming.PaymentTracker;
import com.ktimetracking.clocks.ClockManager;
import com.ktimetracking.hunter.BirdHouseTracker;
import java.awt.image.BufferedImage;
import java.time.Instant;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.WidgetClosed;
import net.runelite.api.widgets.WidgetModalMode;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.EventBus;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.events.RuneScapeProfileChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

@PluginDescriptor(
	name = "KTime Tracking",
	description = "Standalone time tracking: farming patches, bird houses, timers, and stopwatches",
	tags = {"birdhouse", "farming", "hunter", "notifications", "skilling", "stopwatches", "timers", "panel"}
	//conflicts = "Time Tracking"
)
public class KTimeTrackingPlugin extends Plugin
{
	private static final String CONTRACT_COMPLETED = "You've completed a Farming Guild Contract.";

	@Inject private ClientToolbar clientToolbar;
	@Inject private Client client;
	@Inject private EventBus eventBus;

	@Inject private CompostTracker compostTracker;
	@Inject private PaymentTracker paymentTracker;
	@Inject private FarmingTracker farmingTracker;
	@Inject private BirdHouseTracker birdHouseTracker;
	@Inject private FarmingContractManager farmingContractManager;
	@Inject private ClockManager clockManager;
	@Inject private ScheduledExecutorService executorService;
	@Inject private ConfigManager configManager;

	private KTimeTrackingPanel panel;
	private NavigationButton navButton;

	private ScheduledFuture<?> panelUpdateFuture;
	private ScheduledFuture<?> notifierFuture;

	private WorldPoint lastTickLocation;
	private boolean lastTickPostLogin;
	private int lastModalCloseTick = 0;

	@Provides
	KTimeTrackingConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(KTimeTrackingConfig.class);
	}

	@Override
	protected void startUp() throws Exception
	{
		clockManager.loadTimers();
		clockManager.loadStopwatches();
		birdHouseTracker.loadFromConfig();
		farmingTracker.loadCompletionTimes();
		farmingContractManager.loadContractFromConfig();

		eventBus.register(compostTracker);
		eventBus.register(paymentTracker);
		eventBus.register(farmingContractManager);

		final BufferedImage icon = ImageUtil.loadImageResource(getClass(), "watch.png");

		panel = injector.getInstance(KTimeTrackingPanel.class);

		navButton = NavigationButton.builder()
			.tooltip("KTime Tracking")
			.icon(icon)
			.panel(panel)
			.priority(4)
			.build();

		clientToolbar.addNavigation(navButton);

		panelUpdateFuture = executorService.scheduleAtFixedRate(
			this::updatePanel, 200, 200, TimeUnit.MILLISECONDS);
		notifierFuture = executorService.scheduleAtFixedRate(
			this::checkCompletion, 10, 10, TimeUnit.SECONDS);
	}

	@Override
	protected void shutDown() throws Exception
	{
		if (panelUpdateFuture != null)
		{
			panelUpdateFuture.cancel(false);
			panelUpdateFuture = null;
		}
		if (notifierFuture != null)
		{
			notifierFuture.cancel(false);
			notifierFuture = null;
		}

		eventBus.unregister(compostTracker);
		eventBus.unregister(paymentTracker);
		eventBus.unregister(farmingContractManager);

		clientToolbar.removeNavigation(navButton);
		panel = null;
		navButton = null;
		lastTickLocation = null;
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			return;
		}

		final WorldPoint loc = client.getLocalPlayer().getWorldLocation();

		if (lastTickLocation == null)
		{
			lastTickPostLogin = true;
		}

		lastTickLocation = loc;

		if (lastTickPostLogin)
		{
			lastTickPostLogin = false;
			return;
		}

		boolean birdChanged = birdHouseTracker.updateData(loc);
		boolean farmingChanged = farmingTracker.updateData(loc, client.getTickCount() - lastModalCloseTick);
		boolean contractChanged = farmingContractManager.updateData(loc);

		if (birdChanged || farmingChanged || contractChanged)
		{
			panel.update();
		}
	}

	@Subscribe
	public void onRuneScapeProfileChanged(RuneScapeProfileChanged e)
	{
		farmingTracker.loadCompletionTimes();
		birdHouseTracker.loadFromConfig();
		farmingContractManager.loadContractFromConfig();
		panel.update();
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		if (event.getType() == ChatMessageType.GAMEMESSAGE
			&& event.getMessage().equals(CONTRACT_COMPLETED))
		{
			farmingContractManager.setContract(null);
		}
	}

	@Subscribe
	private void onWidgetClosed(WidgetClosed ev)
	{
		if (ev.getModalMode() != WidgetModalMode.NON_MODAL)
		{
			lastModalCloseTick = client.getTickCount();
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (KTimeTrackingConfig.CONFIG_GROUP.equals(event.getGroup()) && panel != null)
		{
			panel.update();
		}
	}

	private void checkCompletion()
	{
		boolean birdChanged = birdHouseTracker.checkCompletion();
		clockManager.checkCompletion();
		farmingTracker.checkCompletion();

		if (birdChanged && panel != null)
		{
			panel.update();
		}
	}

	private void updatePanel()
	{
		if (panel == null)
		{
			return;
		}

		long unitTime = Instant.now().toEpochMilli() / 200;
		if (unitTime % panel.getUpdateInterval() == 0)
		{
			panel.update();
		}
	}
}
