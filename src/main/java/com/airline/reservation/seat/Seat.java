package com.airline.reservation.seat;

public class Seat {
    private final String seatNumber;
    private final String category;
    private boolean available;

    public Seat(String seatNumber, String category) {
        this.seatNumber = seatNumber;
        this.category = category;
        this.available = true;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void assign() {
        this.available = false;
    }
}
