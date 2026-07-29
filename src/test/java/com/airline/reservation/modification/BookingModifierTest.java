package com.airline.reservation.modification;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookingModifierTest {
    @Test
    void modifyReturnsUpdatedBookingMessage() {
        BookingModifier modifier = new BookingModifier();
        String result = modifier.modify("PNR123", "AI101");

        assertEquals("Booking PNR123 updated to AI101", result);
    }
}
