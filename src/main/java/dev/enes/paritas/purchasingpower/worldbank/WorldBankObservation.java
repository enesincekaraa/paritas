package dev.enes.paritas.purchasingpower.worldbank;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record WorldBankObservation(
        @JsonProperty("countryiso3code") String countryCode,
        @JsonProperty("date") String year,
        BigDecimal value
) {
}
