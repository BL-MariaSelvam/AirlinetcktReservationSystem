package com.airline.reservation;

import com.airline.reservation.usecases.UseCaseRegistry;

public class App {
    public static void main(String[] args) {
        System.out.println("Airline Ticket Reservation System");
        System.out.println("Implemented use cases:");
        UseCaseRegistry registry = new UseCaseRegistry();
        for (String useCase : registry.getImplementedUseCases()) {
            System.out.println("- " + useCase);
        }
    }
}
