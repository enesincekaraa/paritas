package dev.enes.paritas.purchasingpower.worldbank;

import java.math.BigDecimal;

public record WorldBankObservation(
        String countryCode,
        String year,
        BigDecimal value
) {
}
