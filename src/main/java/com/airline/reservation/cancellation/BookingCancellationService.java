package com.airline.reservation.cancellation;

public class BookingCancellationService {
    public String cancel(String bookingReference) {
        return "Booking " + bookingReference + " cancelled";
    }
}
