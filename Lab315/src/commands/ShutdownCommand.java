package commands;

import core.ScheduleComponent;
import facade.StudentPlannerFacade;

public class ShutdownCommand implements Command {
    @Override public long getId() { return -1; }
    @Override public ScheduleComponent getEntry() { return null; }
    @Override public void execute(StudentPlannerFacade facade) { facade.shutdown(); }
    @Override public boolean isShutdown() { return true; }
}