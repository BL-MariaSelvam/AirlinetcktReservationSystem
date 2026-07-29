package com.airline.reservation.priority;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PriorityBookingQueueTest {
    @Test
    void higherPriorityRequestsAreProcessedFirst() {
        PriorityBookingQueue queue = new PriorityBookingQueue();
        queue.addRequest(new PriorityBookingQueue.BookingRequest("B1", 1));
        queue.addRequest(new PriorityBookingQueue.BookingRequest("B2", 5));

        PriorityBookingQueue.BookingRequest next = queue.processNext();

        assertEquals("B2", next.bookingReference());
        assertEquals(1, queue.size());
    }

    @Test
    void emptyQueueReturnsNull() {
        PriorityBookingQueue queue = new PriorityBookingQueue();
        assertNull(queue.processNext());
    }
}
