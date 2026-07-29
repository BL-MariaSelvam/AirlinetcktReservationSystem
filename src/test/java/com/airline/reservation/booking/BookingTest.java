package com.airline.reservation.booking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookingTest {
    @Test
    void bookingTransitionsThroughStates() {
        Booking booking = new Booking("PNR123");
        booking.transitionTo(BookingState.PASSENGER_DETAILS);
        booking.transitionTo(BookingState.SEAT_SELECTED);
        booking.transitionTo(BookingState.PAYMENT_PENDING);
        booking.transitionTo(BookingState.CONFIRMED);

        assertEquals(BookingState.CONFIRMED, booking.getState());
    }
}
