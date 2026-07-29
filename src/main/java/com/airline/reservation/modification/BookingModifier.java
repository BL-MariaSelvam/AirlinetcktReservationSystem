package com.airline.reservation.modification;

public class BookingModifier {
    public String modify(String bookingReference, String newFlight) {
        return "Booking " + bookingReference + " updated to " + newFlight;
    }
}
