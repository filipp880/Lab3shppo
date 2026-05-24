package time;

import java.time.LocalDateTime;

public interface TimeInterval {
    boolean contains(LocalDateTime moment);
    boolean overlaps(TimeInterval other);
    LocalDateTime getStart();
    LocalDateTime getEnd();
    String toString();
}