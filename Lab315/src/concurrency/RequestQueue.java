package concurrency;

import commands.Command;
import java.util.LinkedList;
import java.util.Queue;

public class RequestQueue {
    private final Queue<Command> queue = new LinkedList<>();
    private final Object lock = new Object();
    private final int capacity;
    private volatile boolean closed = false;

    public RequestQueue(int capacity) {
        this.capacity = capacity;
    }

    public void enqueue(Command cmd) throws InterruptedException {
        synchronized (lock) {
            while (queue.size() >= capacity && !closed) {
                lock.wait();
            }
            if (closed) return;
            queue.add(cmd);
            System.out.println("[Queue] Event #" + cmd.getId() + " added | in queue: " + queue.size());
            lock.notifyAll();
        }
    }

    public Command dequeue() throws InterruptedException {
        synchronized (lock) {
            while (queue.isEmpty() && !closed) {
                System.out.println("[Queue] Empty - worker waiting...");
                lock.wait();
            }
            if (queue.isEmpty() && closed) return null;
            Command cmd = queue.poll();
            System.out.println("[Queue] Event #" + cmd.getId() + " taken for processing | remaining: " + queue.size());
            lock.notifyAll();
            return cmd;
        }
    }

    public void close() {
        synchronized (lock) {
            closed = true;
            lock.notifyAll();
        }
    }
}