package dev.enes.paritas.purchasingpower.domain;

import java.math.BigDecimal;
import java.util.Objects;

public record PppFactor(String countryCode, int year, BigDecimal value) {

    public PppFactor {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(value, "value must not be null");

        if (!countryCode.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("countryCode must be a three-letter uppercase code");
        }

        if (value.signum() <= 0) {
            throw new IllegalArgumentException("value must be positive");
        }
    }
}
