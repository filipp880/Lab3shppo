package core;

import time.TimeInterval;

public interface ScheduleComponent {
    ScheduleEntryId getId();
    String getDescription();
    TimeInterval getTimeInterval();
    boolean isEvent();
    boolean sameConcreteType(ScheduleComponent other);
}