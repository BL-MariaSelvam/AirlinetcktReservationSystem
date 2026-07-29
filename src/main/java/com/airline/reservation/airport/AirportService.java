package com.airline.reservation.airport;

import java.util.HashMap;
import java.util.Map;

public class AirportService {
    private final Map<String, Airport> airports = new HashMap<>();

    public void addAirport(Airport airport) {
        airports.put(airport.getCode().toUpperCase(), airport);
    }

    public Airport findByCode(String code) {
        return airports.get(code.toUpperCase());
    }
}
