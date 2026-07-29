package com.airline.reservation.flight;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlightSearchServiceTest {
    @Test
    void searchReturnsFlightsMatchingRouteSortedByPrice() {
        FlightSearchService service = new FlightSearchService();
        service.addFlight(new Flight("F101", "Air India", "DEL", "BOM", "08:00", 6500));
        service.addFlight(new Flight("F102", "IndiGo", "DEL", "BOM", "12:00", 5000));

        List<Flight> result = service.search("DEL", "BOM");

        assertEquals(2, result.size());
        assertEquals("F102", result.get(0).getFlightNumber());
        assertEquals("F101", result.get(1).getFlightNumber());
    }
}
