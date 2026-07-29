package com.airline.reservation.notification;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingNotificationServiceTest {
    @Test
    void sendConfirmationReturnsExpectedMessage() {
        BookingNotificationService service = new BookingNotificationService();
        String message = service.sendConfirmation("PNR12");

        assertTrue(message.contains("PNR12"));
    }
}
