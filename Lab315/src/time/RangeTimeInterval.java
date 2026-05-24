package time;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RangeTimeInterval implements TimeInterval {
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private final LocalDateTime start;
    private final LocalDateTime end;

    public RangeTimeInterval(LocalDateTime start, LocalDateTime end) {
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start must be before end");
        }
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean contains(LocalDateTime m) {
        return !m.isBefore(start) && !m.isAfter(end);
    }

    @Override
    public boolean overlaps(TimeInterval other) {
        return contains(other.getStart()) || other.contains(start);
    }

    @Override public LocalDateTime getStart() { return start; }
    @Override public LocalDateTime getEnd() { return end; }

    @Override
    public String toString() {
        return start.format(FMT) + " - " + end.format(FMT);
    }
}