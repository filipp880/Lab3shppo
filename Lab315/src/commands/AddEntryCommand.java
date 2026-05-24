package commands;

import core.ScheduleComponent;
import facade.StudentPlannerFacade;
import java.util.concurrent.atomic.AtomicLong;

public class AddEntryCommand implements Command {
    private static final AtomicLong ID_COUNTER = new AtomicLong(0);
    private final long id;
    private final ScheduleComponent entry;

    public AddEntryCommand(ScheduleComponent entry) {
        this.id = ID_COUNTER.incrementAndGet();
        this.entry = entry;
    }

    @Override public long getId() { return id; }
    @Override public ScheduleComponent getEntry() { return entry; }

    @Override
    public void execute(StudentPlannerFacade facade) {
        facade.addEntry(entry);
    }
}