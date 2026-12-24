package dev.enes.paritas.purchasingpower.persistence;

import dev.enes.paritas.purchasingpower.application.PppFactorRepository;
import dev.enes.paritas.purchasingpower.domain.PppFactor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Repository
public class InMemoryPppFactorRepository implements PppFactorRepository {

    private static final List<PppFactor> FACTORS = List.of(
            new PppFactor("TUR", 2025, new BigDecimal("17.744381")),
            new PppFactor("DEU", 2025, new BigDecimal("0.718883"))
    );


    @Override
    public Optional<PppFactor> find(String countryCode, int year) {
        return FACTORS.stream()
                .filter(f->f.countryCode().equals(countryCode))
                .filter(f->f.year()==year)
                .findFirst();
    }
}
