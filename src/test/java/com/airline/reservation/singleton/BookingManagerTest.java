package com.airline.reservation.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingManagerTest {
    @Test
    void getInstanceReturnsSameSingleton() {
        BookingManager first = BookingManager.getInstance();
        BookingManager second = BookingManager.getInstance();

        assertSame(first, second);
        assertTrue(first.createBooking("PNR11").contains("PNR11"));
    }
}
