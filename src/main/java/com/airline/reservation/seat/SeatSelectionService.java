package com.airline.reservation.seat;

import java.util.ArrayList;
import java.util.List;

public class SeatSelectionService {
    private final List<Seat> seats = new ArrayList<>();

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public boolean selectSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                if (seat.isAvailable()) {
                    seat.assign();
                    return true;
                }
            }
        }
        return false;
    }

    public List<Seat> getAvailableSeats() {
        return seats.stream().filter(Seat::isAvailable).toList();
    }
}
