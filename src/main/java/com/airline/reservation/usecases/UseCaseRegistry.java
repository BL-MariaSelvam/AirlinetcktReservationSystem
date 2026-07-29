package com.airline.reservation.usecases;

import java.util.ArrayList;
import java.util.List;

public class UseCaseRegistry {
    public List<String> getImplementedUseCases() {
        List<String> useCases = new ArrayList<>();
        useCases.add("UC0-ProjectScaffolding");
        return useCases;
    }
}
