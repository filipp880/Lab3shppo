package time;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SimpleTimeInterval implements TimeInterval {
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private final LocalDateTime moment;

    public SimpleTimeInterval(LocalDateTime moment) {
        this.moment = moment;
    }

    @Override public boolean contains(LocalDateTime m) { return moment.equals(m); }
    @Override public boolean overlaps(TimeInterval other) {
        return other.contains(moment);
    }
    @Override public LocalDateTime getStart() { return moment; }
    @Override public LocalDateTime getEnd() { return moment; }

    @Override
    public String toString() {
        return moment.format(FMT);
    }
}