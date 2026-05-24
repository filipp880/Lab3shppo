package facade;

import core.ScheduleComponent;
import core.ScheduleEntryId;
import notifications.NotificationObserver;
import notifications.UpcomingCheckStrategy;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentPlannerFacade {
    private final Object entriesLock = new Object();

    private final Map<ScheduleEntryId, ScheduleComponent> entries = new HashMap<>();

    private final List<NotificationObserver> observers = new ArrayList<>();

    private volatile boolean running = true;

    public void attach(NotificationObserver observer) {
        synchronized (entriesLock) {
            if (!observers.contains(observer)) {
                observers.add(observer);
            }
        }
    }

    public void detach(NotificationObserver observer) {
        synchronized (entriesLock) {
            observers.remove(observer);
        }
    }

    private void notifyObservers(ScheduleComponent entry) {
        List<NotificationObserver> snapshot;
        synchronized (entriesLock) {
            snapshot = new ArrayList<>(observers);
        }
        for (NotificationObserver obs : snapshot) {
            obs.onEntryAdded(entry);
        }
    }

    public void addEntry(ScheduleComponent entry) {
        synchronized (entriesLock) {
            entries.put(entry.getId(), entry);
        }
        notifyObservers(entry);
    }

    public List<ScheduleComponent> listEntries() {
        synchronized (entriesLock) {
            return new ArrayList<>(entries.values());
        }
    }

    public List<ScheduleComponent> getUpcomingEntries(LocalDateTime now, UpcomingCheckStrategy strategy) {
        synchronized (entriesLock) {
            return entries.values().stream()
                    .filter(e -> strategy.isUpcoming(e, now, 15))
                    .collect(Collectors.toList());
        }
    }

    public void checkAndNotify(LocalDateTime now, UpcomingCheckStrategy strategy) {
        getUpcomingEntries(now, strategy).forEach(entry -> {
            long minutes = java.time.temporal.ChronoUnit.MINUTES.between(
                    now, entry.getTimeInterval().getEnd());
            notifyObservers(entry);
        });
    }

    public void shutdown() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }
}