package com.ktimetracking.clocks;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.inject.Singleton;
import com.ktimetracking.KTimeTrackingConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Inject;
import javax.swing.SwingUtilities;
import lombok.Getter;
import net.runelite.client.Notifier;
import net.runelite.client.config.ConfigManager;

@Singleton
public class ClockManager
{
	@Inject
	private ConfigManager configManager;

	@Inject
	private KTimeTrackingConfig config;

	@Inject
	private Notifier notifier;

	@Inject
	private Gson gson;

	@Getter
	private final List<Timer> timers = new CopyOnWriteArrayList<>();

	@Getter
	private final List<Stopwatch> stopwatches = new CopyOnWriteArrayList<>();

	@Getter
	private final ClockTabPanel clockTabPanel = new ClockTabPanel(this);

	void addTimer()
	{
		timers.add(new Timer("Timer " + (timers.size() + 1), config.defaultTimerMinutes() * 60L));
		saveTimers();
		SwingUtilities.invokeLater(clockTabPanel::rebuild);
	}

	void addStopwatch()
	{
		stopwatches.add(new Stopwatch("Stopwatch " + (stopwatches.size() + 1)));
		saveStopwatches();
		SwingUtilities.invokeLater(clockTabPanel::rebuild);
	}

	void removeTimer(Timer timer)
	{
		timers.remove(timer);
		saveTimers();
		SwingUtilities.invokeLater(clockTabPanel::rebuild);
	}

	void removeStopwatch(Stopwatch stopwatch)
	{
		stopwatches.remove(stopwatch);
		saveStopwatches();
		SwingUtilities.invokeLater(clockTabPanel::rebuild);
	}

	public void saveTimers()
	{
		configManager.setConfiguration(KTimeTrackingConfig.CONFIG_GROUP, KTimeTrackingConfig.TIMERS,
			gson.toJson(timers));
	}

	public void saveStopwatches()
	{
		configManager.setConfiguration(KTimeTrackingConfig.CONFIG_GROUP, KTimeTrackingConfig.STOPWATCHES,
			gson.toJson(stopwatches));
	}

	public void loadTimers()
	{
		String json = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, KTimeTrackingConfig.TIMERS);
		timers.clear();
		if (json != null && !json.isEmpty())
		{
			try
			{
				List<Timer> loaded = gson.fromJson(json, new TypeToken<List<Timer>>(){}.getType());
				if (loaded != null)
				{
					timers.addAll(loaded);
				}
			}
			catch (Exception e)
			{
				// corrupted config — start fresh
			}
		}
	}

	public void loadStopwatches()
	{
		String json = configManager.getConfiguration(KTimeTrackingConfig.CONFIG_GROUP, KTimeTrackingConfig.STOPWATCHES);
		stopwatches.clear();
		if (json != null && !json.isEmpty())
		{
			try
			{
				List<Stopwatch> loaded = gson.fromJson(json, new TypeToken<List<Stopwatch>>(){}.getType());
				if (loaded != null)
				{
					stopwatches.addAll(loaded);
				}
			}
			catch (Exception e)
			{
				// corrupted config — start fresh
			}
		}
	}

	/**
	 * Checks for completed timers and fires notifications. Called every 10s by the plugin.
	 */
	public boolean checkCompletion()
	{
		boolean changed = false;
		for (Timer timer : timers)
		{
			if (timer.isActive() && timer.getDisplayTime() == 0)
			{
				timer.pause();
				changed = true;
				notifier.notify(config.timerNotification(), "[" + timer.getName() + "] has finished counting down.");
			}
		}
		return changed;
	}

	public long getActiveTimerCount()
	{
		return timers.stream().filter(Timer::isActive).count();
	}

	public long getActiveStopwatchCount()
	{
		return stopwatches.stream().filter(Stopwatch::isActive).count();
	}
}
