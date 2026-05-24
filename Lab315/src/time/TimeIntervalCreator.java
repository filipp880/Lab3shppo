package time;

import java.time.LocalDateTime;

public interface TimeIntervalCreator {
    TimeInterval createTimeInterval(LocalDateTime start, LocalDateTime end);
    String getTypeName();
}