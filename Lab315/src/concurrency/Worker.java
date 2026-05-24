package concurrency;

import commands.Command;
import core.ScheduleComponent;
import facade.StudentPlannerFacade;
import java.util.Random;

public class Worker extends Thread {
    private final int id;
    private final RequestQueue queue;
    private final StudentPlannerFacade facade;
    private final Random random = new Random();
    private int processedCount = 0;

    public Worker(int id, RequestQueue queue, StudentPlannerFacade facade) {
        this.id = id;
        this.queue = queue;
        this.facade = facade;
        setName("Worker-" + id);
    }

    @Override
    public void run() {
        System.out.println("[Worker-" + id + "] Ready to process events.");
        try {
            while (true) {
                Command cmd = queue.dequeue();
                if (cmd == null) break;
                System.out.println("[Worker-" + id + "] Processing event #" + cmd.getId());
                cmd.execute(facade);
                Thread.sleep(random.nextInt(400) + 200);
                ScheduleComponent entry = cmd.getEntry();
                if (entry != null) {
                    printEventDetails(cmd.getId(), entry);
                }
                processedCount++;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[Worker-" + id + "] Processed events: " + processedCount);
    }

    private void printEventDetails(long id, ScheduleComponent entry) {
        System.out.println("\nENTRY: Event #" + id + " | Status: Added to schedule");
        System.out.println("----------------------------");
        System.out.println("* " + entry.getDescription() + " | " + entry.getTimeInterval());
        System.out.println("* Type: " + (entry.isEvent() ? "EVENT" : "NOTE"));
        System.out.println("----------------------------\n");
    }

    public int getProcessedCount() {
        return processedCount;
    }
}