package core;

import time.TimeInterval;

public class BaseScheduleEntry implements ScheduleComponent {
    private final ScheduleEntryId id;
    private final String description;
    private final TimeInterval timeInterval;
    private final boolean isEvent;

    public BaseScheduleEntry(ScheduleEntryId id, String description,
                             TimeInterval timeInterval, boolean isEvent) {
        this.id = id;
        this.description = description;
        this.timeInterval = timeInterval;
        this.isEvent = isEvent;
    }

    @Override public ScheduleEntryId getId() { return id; }
    @Override public String getDescription() { return description; }
    @Override public TimeInterval getTimeInterval() { return timeInterval; }
    @Override public boolean isEvent() { return isEvent; }

    @Override
    public boolean sameConcreteType(ScheduleComponent other) {
        return other.getClass() == this.getClass();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s",
                timeInterval, description, isEvent ? "EVENT" : "NOTE");
    }
}