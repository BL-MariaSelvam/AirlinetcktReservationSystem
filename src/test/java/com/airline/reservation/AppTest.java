package com.airline.reservation;

import com.airline.reservation.usecases.UseCaseRegistry;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void registryContainsScaffoldingUseCase() {
        UseCaseRegistry registry = new UseCaseRegistry();
        assertNotNull(registry.getImplementedUseCases());
        assertFalse(registry.getImplementedUseCases().isEmpty());
    }
}
