package commands;

import core.ScheduleComponent;
import facade.StudentPlannerFacade;

public interface Command {
    void execute(StudentPlannerFacade facade);
    long getId();
    default boolean isShutdown() { return false; }
    default ScheduleComponent getEntry() { return null; }
}