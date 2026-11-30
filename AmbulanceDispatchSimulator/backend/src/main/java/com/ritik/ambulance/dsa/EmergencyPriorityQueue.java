package com.ritik.ambulance.dsa;

import java.util.Comparator;
import java.util.PriorityQueue;
import com.ritik.ambulance.model.Emergency;

public class EmergencyPriorityQueue {
    private final PriorityQueue<Emergency> queue = new PriorityQueue<>(
        Comparator.comparingInt((Emergency e) -> rank(e.getPriority()))
            .thenComparing(Emergency::getCreatedAt)
    );

    public void add(Emergency emergency) { queue.offer(emergency); }
    public Emergency poll() { return queue.poll(); }
    public boolean isEmpty() { return queue.isEmpty(); }
    public int size() { return queue.size(); }

    private static int rank(String priority) {
        return switch (priority.toUpperCase()) {
            case "CRITICAL" -> 1;
            case "HIGH" -> 2;
            case "MEDIUM" -> 3;
            default -> 4;
        };
    }
}
