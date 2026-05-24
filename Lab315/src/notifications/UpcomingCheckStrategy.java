package notifications;

import java.time.LocalDateTime;
import core.ScheduleComponent;

public interface UpcomingCheckStrategy {
    boolean isUpcoming(ScheduleComponent entry, LocalDateTime now, long thresholdMinutes);
}