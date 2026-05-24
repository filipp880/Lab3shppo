package notifications;

import core.ScheduleComponent;

public class ConsoleNotificationObserver implements NotificationObserver {
    @Override
    public void onEntryAdded(ScheduleComponent entry) {
        System.out.println("[Observer] Event added: " + entry.getDescription());
    }

    @Override
    public void notifyUpcoming(ScheduleComponent entry, long minutes) {

    }
}