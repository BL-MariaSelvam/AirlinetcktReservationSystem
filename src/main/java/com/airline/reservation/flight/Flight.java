package com.airline.reservation.flight;

public class Flight {
    private final String flightNumber;
    private final String airline;
    private final String source;
    private final String destination;
    private final String departureTime;
    private final double price;

    public Flight(String flightNumber, String airline, String source, String destination, String departureTime, double price) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public double getPrice() {
        return price;
    }
}
