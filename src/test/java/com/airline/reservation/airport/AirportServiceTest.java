package com.airline.reservation.airport;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AirportServiceTest {
    @Test
    void addAndFindAirportByCode() {
        AirportService service = new AirportService();
        service.addAirport(new Airport("DEL", "Indira Gandhi", "Delhi"));

        Airport airport = service.findByCode("del");

        assertEquals("DEL", airport.getCode());
        assertEquals("Delhi", airport.getCity());
    }

    @Test
    void unknownCodeReturnsNull() {
        AirportService service = new AirportService();
        assertNull(service.findByCode("XYZ"));
    }
}
