package concurrency;

import notifications.*;
import facade.StudentPlannerFacade;
import java.time.LocalDateTime;

public class NotificationThread extends Thread {
    private final StudentPlannerFacade facade;
    private final NotificationObserver observer;
    private final UpcomingCheckStrategy strategy;
    private final long checkIntervalMs;
    private volatile boolean running = true;
    private final Object notificationLock = new Object();

    public NotificationThread(StudentPlannerFacade facade,
                              NotificationObserver observer,
                              UpcomingCheckStrategy strategy,
                              long checkIntervalMs) {
        this.facade = facade;
        this.observer = observer;
        this.strategy = strategy;
        this.checkIntervalMs = checkIntervalMs;
        setName("NotificationChecker");
        setDaemon(true);
    }

    @Override
    public void run() {
        System.out.println("Notification thread started (check interval: " +
                checkIntervalMs/1000 + " sec)");
        while (running) {
            try {
                synchronized (notificationLock) {
                    notificationLock.wait(checkIntervalMs);
                }
                if (!running) break;
                checkAndNotify();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Notification thread finished");
    }

    private void checkAndNotify() {
        var now = LocalDateTime.now();
        facade.getUpcomingEntries(now, strategy).forEach(entry -> {
            long minutes = java.time.temporal.ChronoUnit.MINUTES.between(
                    now, entry.getTimeInterval().getEnd());
            observer.notifyUpcoming(entry, minutes);
        });
    }

    public void shutdown() {
        running = false;
        synchronized (notificationLock) { notificationLock.notifyAll(); }
    }
}