package dev.enes.paritas.purchasingpower.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class PurchasingPowerCalculator {

    private static final int RESULT_SCALE = 2;

    public BigDecimal convert(BigDecimal amount, PppFactor source, PppFactor target){

        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(source, "source must not be null");
        Objects.requireNonNull(target, "target must not be null");

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (source.year() != target.year()) {
            throw new IllegalArgumentException("source and target must belong to the same year");
        }

        return amount.multiply(target.value()).divide(source.value(),RESULT_SCALE, RoundingMode.HALF_UP);
    }
}
