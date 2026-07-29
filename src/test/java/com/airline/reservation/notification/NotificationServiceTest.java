package com.airline.reservation.notification;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificationServiceTest {
    @Test
    void sendReturnsChannelAndMessage() {
        NotificationService service = new NotificationService();
        String result = service.send("email", "Booking confirmed");

        assertEquals("email: Booking confirmed", result);
    }
}
