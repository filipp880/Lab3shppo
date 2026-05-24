package commands;

import facade.StudentPlannerFacade;

public class ListEntriesCommand implements Command {
    @Override
    public void execute(StudentPlannerFacade facade) {
        System.out.println("\nSCHEDULE:");
        facade.listEntries().forEach(e -> System.out.println("  - " + e));
        System.out.println();
    }

    @Override
    public long getId() {
        return 0;
    }
}