package dev.enes.paritas.purchasingpower.application;

import dev.enes.paritas.purchasingpower.web.PurchasingPowerResponse;
import dev.enes.paritas.purchasingpower.domain.PppFactor;
import dev.enes.paritas.purchasingpower.domain.PurchasingPowerCalculator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PurchasingPowerService {

    private final PppFactorRepository repository;
    private final PurchasingPowerCalculator calculator;

    public PurchasingPowerService(PppFactorRepository repository, PurchasingPowerCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }


    public BigDecimal convert(BigDecimal amount, String from, String to, int year){
        PppFactor source = findFactor(from,year);
        PppFactor target = findFactor(to, year);
        return calculator.convert(amount,source,target);
    }

    private PppFactor findFactor(String countryCode, int year) {
        return repository.find(countryCode,year)
                .orElseThrow(()-> new PppFactorNotFoundException(countryCode,year));
    }
}
