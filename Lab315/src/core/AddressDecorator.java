package core;

import time.TimeInterval;

public class AddressDecorator implements ScheduleComponent {
    private final ScheduleComponent wrapped;
    private final String address;

    public AddressDecorator(ScheduleComponent wrapped, String address) {
        this.wrapped = wrapped;
        this.address = address;
    }

    @Override public ScheduleEntryId getId() { return wrapped.getId(); }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " @ " + address;
    }

    @Override
    public TimeInterval getTimeInterval() {
        return wrapped.getTimeInterval();
    }

    @Override
    public boolean isEvent() { return wrapped.isEvent(); }

    @Override
    public boolean sameConcreteType(ScheduleComponent other) {
        return other.getClass() == this.getClass();
    }

    @Override
    public String toString() {
        return wrapped.toString() + " [" + address + "]";
    }
}