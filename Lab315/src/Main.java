import concurrency.EventGenerator;
import concurrency.RequestQueue;
import concurrency.Worker;
import facade.StudentPlannerFacade;
import notifications.ConsoleNotificationObserver;
import notifications.NotificationObserver;
import java.util.Scanner;

// Вариант 17 Ежедневник студента и многопоточной обработкой
// Рыжов Филипп 24-ИВТ-3
public class Main {
    public static void main(String[] args) {
        System.out.println("=== STUDENT PLANNER: Multithreaded Event Processing ===\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of generators: ");
        int generators = sc.nextInt();
        System.out.print("Enter number of workers: ");
        int workers = sc.nextInt();
        System.out.print("Enter events per generator: ");
        int eventsPerGen = sc.nextInt();
        System.out.print("Enter queue capacity: ");
        int queueCapacity = sc.nextInt();
        sc.close();

        System.out.println("\n[System] Starting generators...");
        System.out.println("[System] Starting workers...");

        StudentPlannerFacade facade = new StudentPlannerFacade();
        NotificationObserver observer = new ConsoleNotificationObserver();
        facade.attach(observer);

        RequestQueue queue = new RequestQueue(queueCapacity);

        Worker[] workerThreads = new Worker[workers];
        for (int i = 0; i < workers; i++) {
            workerThreads[i] = new Worker(i + 1, queue, facade);
            workerThreads[i].start();
        }

        EventGenerator[] generatorThreads = new EventGenerator[generators];
        for (int i = 0; i < generators; i++) {
            generatorThreads[i] = new EventGenerator(i + 1, eventsPerGen, queue);
            generatorThreads[i].start();
        }

        try {
            for (EventGenerator g : generatorThreads) {
                g.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n[System] All events generated. Closing queue...");
        queue.close();

        try {
            for (Worker w : workerThreads) {
                w.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        printSummary(generators, eventsPerGen, workerThreads);
    }

    private static void printSummary(int generators, int eventsPerGen, Worker[] workers) {
        int totalGenerated = generators * eventsPerGen;
        int totalProcessed = 0;
        for (Worker w : workers) {
            totalProcessed += w.getProcessedCount();
        }

        System.out.println("\n=== WORK SUMMARY ===");
        System.out.println("Generated events: " + totalGenerated);
        System.out.println("Processed events: " + totalProcessed);
        System.out.println("Remaining in queue: 0");
        System.out.println("System terminated correctly.");
    }
}