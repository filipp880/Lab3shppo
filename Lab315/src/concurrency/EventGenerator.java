package concurrency;

import builder.ScheduleEntryBuilder;
import commands.AddEntryCommand;
import core.ScheduleComponent;
import time.SimpleIntervalCreator;
import time.TimeInterval;
import time.TimeIntervalCreator;
import time.RangeIntervalCreator;
import java.time.LocalDateTime;
import java.util.Random;

public class EventGenerator extends Thread {
    private final int id;
    private final int eventsCount;
    private final RequestQueue queue;
    private final Random random = new Random();
    private final TimeIntervalCreator pointCreator = new SimpleIntervalCreator();
    private final TimeIntervalCreator rangeCreator = new RangeIntervalCreator();
    private final String[] descriptions = {"Lecture", "Lab Work", "Consultation", "Seminar", "Project Deadline", "Meeting"};
    private final String[] addresses = {"Room 305", "Room 412", "Building B", "Online", "Library"};

    public EventGenerator(int id, int eventsCount, RequestQueue queue) {
        this.id = id;
        this.eventsCount = eventsCount;
        this.queue = queue;
        setName("Generator-" + id);
    }

    @Override
    public void run() {
        System.out.println("[Generator-" + id + "] Starting event generation...");
        try {
            for (int i = 0; i < eventsCount; i++) {
                ScheduleComponent event = generateRandomEvent();
                AddEntryCommand cmd = new AddEntryCommand(event);
                queue.enqueue(cmd);
                Thread.sleep(random.nextInt(300) + 100);
            }
            System.out.println("[Generator-" + id + "] Generated events: " + eventsCount);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private ScheduleComponent generateRandomEvent() {
        boolean isEvent = random.nextBoolean();
        String desc = descriptions[random.nextInt(descriptions.length)];
        LocalDateTime start = LocalDateTime.now().plusMinutes(random.nextInt(60) + 5);
        LocalDateTime end = isEvent ? start.plusMinutes(random.nextInt(60) + 30) : start;
        String address = isEvent ? addresses[random.nextInt(addresses.length)] : null;
        TimeIntervalCreator creator = start.equals(end) ? pointCreator : rangeCreator;
        TimeInterval interval = creator.createTimeInterval(start, end);

        ScheduleEntryBuilder builder = new ScheduleEntryBuilder()
                .withDescription(desc)
                .withTimeInterval(interval)
                .withAddress(address);
        if (isEvent) builder = builder.asEvent();
        else builder = builder.asNote();

        return builder.build();
    }
}