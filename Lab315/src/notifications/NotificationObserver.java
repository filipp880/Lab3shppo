package notifications;

import core.ScheduleComponent;

public interface NotificationObserver {
    void onEntryAdded(ScheduleComponent entry);

    void notifyUpcoming(ScheduleComponent entry, long minutes);
}