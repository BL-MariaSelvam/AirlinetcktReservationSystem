package com.airline.reservation.usecases;

import java.util.ArrayList;
import java.util.List;

public class UseCaseRegistry {
    public List<String> getImplementedUseCases() {
        List<String> useCases = new ArrayList<>();
        useCases.add("UC0-ProjectScaffolding");
        useCases.add("UC1-UserRegistrationandAuthentication");
        useCases.add("UC2-FlightSearchOperations");
        useCases.add("UC3-SeatSelectionandAssignment");
        useCases.add("UC4-BookingCreationStatePattern");
        useCases.add("UC5-PaymentMethodsInterfaceImplementation");
        useCases.add("UC6-NotificationService");
        useCases.add("UC7-BookingModification");
        useCases.add("UC8-BookingCancellation");
        useCases.add("UC9-AirportManagement");
        useCases.add("UC10-PriorityBookingQueue");
        useCases.add("UC11-BookingManagerSingleton");
        useCases.add("UC12-BookingNotifications");
        useCases.add("UC13-BookingReports");
        return useCases;
    }
}
