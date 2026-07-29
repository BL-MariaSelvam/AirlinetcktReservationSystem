package com.airline.reservation;

import com.airline.reservation.usecases.UseCaseRegistry;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AppTest {
    @Test
    void registryContainsScaffoldingUseCase() {
        UseCaseRegistry registry = new UseCaseRegistry();
        assertNotNull(registry.getImplementedUseCases());
        assertFalse(registry.getImplementedUseCases().isEmpty());
    }
}
