package builder;

import core.*;
import time.*;

public class ScheduleEntryBuilder {
    private ScheduleEntryId id;
    private String description;
    private TimeInterval timeInterval;
    private boolean isEvent;
    private String address;

    public ScheduleEntryBuilder withId(ScheduleEntryId id) {
        this.id = id;
        return this;
    }

    public ScheduleEntryBuilder withDescription(String desc) {
        this.description = desc;
        return this;
    }

    public ScheduleEntryBuilder withTimeInterval(TimeInterval ti) {
        this.timeInterval = ti;
        return this;
    }
    // Помечаем как событие (может иметь адрес_
    public ScheduleEntryBuilder asEvent() {
        this.isEvent = true;
        return this;
    }
    // заметка (адрес не нужен)
    public ScheduleEntryBuilder asNote() {
        this.isEvent = false;
        return this;
    }

    public ScheduleEntryBuilder withAddress(String addr) {
        this.address = addr;
        return this;
    }
    // Если ID не задан — генерируем
    public ScheduleComponent build() {
        if (id == null) id = ScheduleEntryId.generate();
        if (description == null || timeInterval == null) {
            throw new IllegalStateException("Required fields missing");
        }
        ScheduleComponent base = new BaseScheduleEntry(
                id, description, timeInterval, isEvent);
        return (address != null && isEvent)
                ? new AddressDecorator(base, address)
                : base;
    }
}