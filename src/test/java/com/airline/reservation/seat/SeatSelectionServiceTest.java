package com.airline.reservation.seat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SeatSelectionServiceTest {
    @Test
    void selectSeatMarksItUnavailable() {
        SeatSelectionService service = new SeatSelectionService();
        service.addSeat(new Seat("12A", "Window"));

        assertTrue(service.selectSeat("12A"));
        assertFalse(service.selectSeat("12A"));
    }
}
