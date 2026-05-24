package core;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public final class ScheduleEntryId {
    private static final AtomicLong COUNTER = new AtomicLong(0);
    private final long value;

    private ScheduleEntryId(long value) {
        this.value = value;
    }

    public static ScheduleEntryId generate() {
        return new ScheduleEntryId(COUNTER.incrementAndGet());
    }
    public long getValue() { return value; }

    //это стандартный паттерн для equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ScheduleEntryId that = (ScheduleEntryId) o;
        return value == that.value;
    }

    @Override
    public int hashCode() { return Objects.hash(value); }

    @Override
    public String toString() { return "ID-" + value; }
}