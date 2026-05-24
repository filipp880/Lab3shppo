package time;

import java.time.LocalDateTime;

public class SimpleIntervalCreator implements TimeIntervalCreator {
    @Override
    public TimeInterval createTimeInterval(LocalDateTime start, LocalDateTime end) {
        if (!start.equals(end)) {
            throw new IllegalArgumentException("Simple interval requires same start/end");
        }
        return new SimpleTimeInterval(start);
    }

    @Override public String getTypeName() { return "POINT"; }
}