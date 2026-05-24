package time;

import java.time.LocalDateTime;

public class RangeIntervalCreator implements TimeIntervalCreator {
    @Override
    public TimeInterval createTimeInterval(LocalDateTime start, LocalDateTime end) {
        return new RangeTimeInterval(start, end);
    }

    @Override public String getTypeName() { return "RANGE"; }
}