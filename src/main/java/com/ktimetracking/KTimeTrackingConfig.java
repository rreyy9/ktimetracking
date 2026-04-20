package com.ktimetracking;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Notification;
import net.runelite.client.config.Units;

@ConfigGroup("ktimetracking")
public interface KTimeTrackingConfig extends Config
{
	String CONFIG_GROUP = "ktimetracking";
	String FARM_TICK_OFFSET = "farmTickOffset";
	String FARM_TICK_OFFSET_PRECISION = "farmTickOffsetPrecision";
	String AUTOWEED = "autoweed";
	String BIRD_HOUSE = "birdhouse";
	String TIMERS = "timers";
	String STOPWATCHES = "stopwatches";
	String PREFER_SOONEST = "preferSoonest";
	String NOTIFY = "notify";
	String BIRDHOUSE_NOTIFY = "birdHouseNotification";
	String COMPOST = "compost";
	String PROTECTED = "protected";

	@ConfigItem(
		keyName = "timeFormatMode",
		name = "Time format",
		description = "What format to display times in.",
		position = 1
	)
	default TimeFormatMode timeFormatMode()
	{
		return TimeFormatMode.ABSOLUTE_24H;
	}

	@ConfigItem(
		keyName = "timerNotification",
		name = "Timer notification",
		description = "Notify you whenever a timer has finished counting down.",
		position = 2
	)
	default Notification timerNotification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "stopwatchNotification",
		name = "Stopwatch notification",
		description = "Notify you when a stopwatch is started or stopped.",
		position = 3
	)
	default Notification stopwatchNotification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "farmingNotification",
		name = "Farming notification",
		description = "Notify you when a farming patch is ready to harvest.",
		position = 4
	)
	default Notification farmingNotification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "birdHouseNotification",
		name = "Bird house notification",
		description = "Notify you when your bird houses are ready to collect.",
		position = 5
	)
	default Notification birdHouseNotification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "preferSoonest",
		name = "Prefer soonest",
		description = "Show the soonest (rather than latest) completion time when multiple patches are growing.",
		position = 6
	)
	default boolean preferSoonest()
	{
		return false;
	}

	@ConfigItem(
		keyName = "activeTab",
		name = "",
		description = "",
		hidden = true
	)
	default Tab activeTab()
	{
		return Tab.OVERVIEW;
	}

	@ConfigItem(
		keyName = "activeTab",
		name = "",
		description = ""
	)
	void setActiveTab(Tab tab);

	@ConfigItem(
		keyName = "sortOrder",
		name = "Sort order",
		description = "The order that patches/trackers are sorted in the overview tab.",
		position = 7
	)
	default SortOrder sortOrder()
	{
		return SortOrder.NEXT_READY;
	}

	@ConfigItem(
		keyName = "defaultTimerMinutes",
		name = "Default timer duration",
		description = "The default duration (in minutes) for new timers.",
		position = 8
	)
	@Units(Units.MINUTES)
	default int defaultTimerMinutes()
	{
		return 20;
	}

	@ConfigItem(
		keyName = "farmingContractInfoBox",
		name = "Show farming contract infobox",
		description = "Show an infobox of your current farming contract when inside the farming guild.",
		position = 9
	)
	default boolean farmingContractInfoBox()
	{
		return true;
	}
}
