package com.airline.reservation.notification;

public class BookingNotificationService {
    public String sendConfirmation(String bookingReference) {
        return "Confirmation sent for booking " + bookingReference;
    }
}
