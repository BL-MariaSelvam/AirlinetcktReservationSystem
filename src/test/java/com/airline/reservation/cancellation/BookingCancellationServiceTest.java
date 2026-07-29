package com.airline.reservation.cancellation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookingCancellationServiceTest {
    @Test
    void cancelReturnsCancellationMessage() {
        BookingCancellationService service = new BookingCancellationService();
        String result = service.cancel("PNR123");

        assertEquals("Booking PNR123 cancelled", result);
    }
}
