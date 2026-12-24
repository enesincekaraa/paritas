package dev.enes.paritas.purchasingpower.application;

import dev.enes.paritas.purchasingpower.web.PurchasingPowerResponse;
import dev.enes.paritas.purchasingpower.domain.PppFactor;
import dev.enes.paritas.purchasingpower.domain.PurchasingPowerCalculator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PurchasingPowerService {

    private static final List<PppFactor> FACTORS = List.of(
            new PppFactor("TUR", 2025, new BigDecimal("17.744381")),
            new PppFactor("DEU", 2025, new BigDecimal("0.718883"))
    );


    private final PurchasingPowerCalculator calculator;

    public PurchasingPowerService(PurchasingPowerCalculator calculator) {
        this.calculator = calculator;
    }


    public PurchasingPowerResponse convert(BigDecimal amount, String from, String to, int year){
        PppFactor source = findFactor(from,year);
        PppFactor target = findFactor(to, year);

        BigDecimal equivalentAmount = calculator.convert(amount,source,target);
        return new PurchasingPowerResponse(amount,from,to,year,equivalentAmount);

    }

    private PppFactor findFactor(String countryCode, int year) {
        return FACTORS.stream()
                .filter(factor -> factor.countryCode().equals(countryCode))
                .filter(factor -> factor.year() == year)
                .findFirst()
                .orElseThrow(() -> new PppFactorNotFoundException(countryCode , year));
    }
}
