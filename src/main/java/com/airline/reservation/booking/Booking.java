package com.airline.reservation.booking;

public class Booking {
    private final String bookingReference;
    private BookingState state;

    public Booking(String bookingReference) {
        this.bookingReference = bookingReference;
        this.state = BookingState.INITIATED;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public BookingState getState() {
        return state;
    }

    public void transitionTo(BookingState nextState) {
        if (state == BookingState.INITIATED && nextState == BookingState.PASSENGER_DETAILS) {
            state = nextState;
        } else if (state == BookingState.PASSENGER_DETAILS && nextState == BookingState.SEAT_SELECTED) {
            state = nextState;
        } else if (state == BookingState.SEAT_SELECTED && nextState == BookingState.PAYMENT_PENDING) {
            state = nextState;
        } else if (state == BookingState.PAYMENT_PENDING && nextState == BookingState.CONFIRMED) {
            state = nextState;
        } else if (nextState == BookingState.CANCELLED) {
            state = BookingState.CANCELLED;
        }
    }
}
