package dev.enes.paritas.purchasingpower.application;

import dev.enes.paritas.purchasingpower.domain.PppFactor;

import java.util.Optional;

public interface PppFactorRepository {
    Optional<PppFactor> find(String countryCode, int year);

    void save(PppFactor factor);
}
