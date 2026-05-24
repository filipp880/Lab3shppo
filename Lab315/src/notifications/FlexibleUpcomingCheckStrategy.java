package notifications;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import core.ScheduleComponent;

public class FlexibleUpcomingCheckStrategy implements UpcomingCheckStrategy {
    private final long thresholdMinutes;

    public FlexibleUpcomingCheckStrategy(long thresholdMinutes) {
        this.thresholdMinutes = thresholdMinutes;
    }

    @Override
    public boolean isUpcoming(ScheduleComponent entry, LocalDateTime now, long thresholdMinutes) {
        var end = entry.getTimeInterval().getEnd();
        if (end.isBefore(now)) return false;
        long minutes = ChronoUnit.MINUTES.between(now, end);
        return minutes >= 0 && minutes <= thresholdMinutes;
    }
}