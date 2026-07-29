package com.airline.reservation.notification;

public class NotificationService {
    public String send(String channel, String message) {
        return channel + ": " + message;
    }
}
