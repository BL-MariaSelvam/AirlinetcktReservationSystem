package com.airline.reservation.singleton;

public class BookingManager {
    private static final BookingManager INSTANCE = new BookingManager();

    private BookingManager() {
    }

    public static BookingManager getInstance() {
        return INSTANCE;
    }

    public String createBooking(String bookingReference) {
        return "Booking created: " + bookingReference;
    }
}
