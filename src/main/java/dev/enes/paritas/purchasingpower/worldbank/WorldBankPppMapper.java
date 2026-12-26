package dev.enes.paritas.purchasingpower.worldbank;

import dev.enes.paritas.purchasingpower.domain.PppFactor;

import java.util.List;

public final class WorldBankPppMapper {

    public List<PppFactor> toPppFactors(List<WorldBankObservation> observations){
        return observations.stream()
                .filter(this::isComplete)
                .map(this::toPppFactor)
                .toList();
    }

    private boolean isComplete(WorldBankObservation observation){
        return observation.value() != null
                && observation.countryCode() != null
                && !observation.countryCode().isBlank();
    }

    private PppFactor toPppFactor(WorldBankObservation observation){
        return new PppFactor(
                observation.countryCode(),
                Integer.parseInt(observation.year()),
                observation.value()
        );
    }
}
