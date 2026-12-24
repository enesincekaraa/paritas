package dev.enes.paritas.purchasingpower.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class PurchasingPowerCalculatorTest {

    private static final PppFactor TURKIYE_2025 =
            new PppFactor("TUR", 2025, new BigDecimal("17.744381"));
    private static final PppFactor GERMANY_2025 =
            new PppFactor("DEU", 2025, new BigDecimal("0.718883"));
    private static final PppFactor GERMANY_2020 =
            new PppFactor("DEU", 2020, new BigDecimal("0.750322"));

    private final PurchasingPowerCalculator calculator = new PurchasingPowerCalculator();

    @Test
    void convertsAmountToEquivalentPurchasingPower() {
        BigDecimal result = calculator.convert(new BigDecimal("60000"), TURKIYE_2025, GERMANY_2025);

        assertThat(result).isEqualByComparingTo("2430.80");
    }

    @Test
    void returnsSameAmountWhenCountriesAreTheSame() {
        BigDecimal result = calculator.convert(new BigDecimal("60000"), TURKIYE_2025, TURKIYE_2025);

        assertThat(result).isEqualByComparingTo("60000");
    }

    @Test
    void rejectsFactorsFromDifferentYears() {
        assertThatThrownBy(() ->
                calculator.convert(new BigDecimal("60000"), TURKIYE_2025, GERMANY_2020))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("source and target must belong to the same year");
    }

    @Test
    void rejectsNonPositiveAmount() {
        assertThatThrownBy(() ->
                calculator.convert(BigDecimal.ZERO, TURKIYE_2025, GERMANY_2025))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount must be positive");
    }

    @Test
    void rejectsZeroPppValue() {
        assertThatThrownBy(() -> new PppFactor("TUR", 2025, BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("value must be positive");
    }
}