package com.airline.reservation.priority;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityBookingQueue {
    private final Queue<BookingRequest> queue = new PriorityQueue<>(Comparator.comparingInt(BookingRequest::priority).reversed());

    public void addRequest(BookingRequest request) {
        queue.add(request);
    }

    public BookingRequest processNext() {
        return queue.poll();
    }

    public int size() {
        return queue.size();
    }

    public record BookingRequest(String bookingReference, int priority) {
    }
}
