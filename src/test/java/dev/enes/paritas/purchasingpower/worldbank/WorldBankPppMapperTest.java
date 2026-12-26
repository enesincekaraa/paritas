package dev.enes.paritas.purchasingpower.worldbank;

import dev.enes.paritas.purchasingpower.domain.PppFactor;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;


class WorldBankPppMapperTest {

    private static final WorldBankObservation TURKIYE =
            new WorldBankObservation("TUR", "2025", new BigDecimal("17.744381"));

    private static final PppFactor TURKIYE_FACTOR =
            new PppFactor("TUR", 2025, new BigDecimal("17.744381"));


    private final WorldBankPppMapper mapper = new WorldBankPppMapper();


    @Test
    void convertsObservationToPppFactor(){
        List<PppFactor> factors = mapper.toPppFactors(List.of(TURKIYE));
        assertThat(factors).containsExactly(TURKIYE_FACTOR);
    }

    @Test
    void skipsObservationWithoutValue(){
        WorldBankObservation arabWorld = new WorldBankObservation("ARB", "2025", null);
        List<PppFactor> factors = mapper.toPppFactors(List.of(TURKIYE, arabWorld));

        assertThat(factors).containsExactly(TURKIYE_FACTOR);
    }


    @Test
    void skipsObservationWithoutCountryCode() {
        WorldBankObservation unknown = new WorldBankObservation("", "2025", new BigDecimal("5"));

        List<PppFactor> factors = mapper.toPppFactors(List.of(TURKIYE, unknown));

        assertThat(factors).containsExactly(TURKIYE_FACTOR);
    }

    @Test
    void rejectsInvalidValue() {
        WorldBankObservation invalid = new WorldBankObservation("TUR", "2025", new BigDecimal("-1"));

        assertThatThrownBy(() -> mapper.toPppFactors(List.of(invalid)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("value must be positive");
    }



}