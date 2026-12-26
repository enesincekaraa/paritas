package dev.enes.paritas.purchasingpower.persistence;

import dev.enes.paritas.purchasingpower.application.PppFactorRepository;
import dev.enes.paritas.purchasingpower.domain.PppFactor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Transactional
class JdbcPppFactorRepositoryTest {

    @Autowired
    private PppFactorRepository repository;

    @Test
    void savesNewFactor(){
        PppFactor usa = new PppFactor("USA",2025,new BigDecimal("1"));

        repository.save(usa);

        assertThat(repository.find("USA",2025)).contains(usa);
    }


    @Test
    void updatesExistingFactor() {
        PppFactor corrected = new PppFactor("TUR", 2025, new BigDecimal("18.5"));
        repository.save(corrected);
        assertThat(repository.find("TUR", 2025)).contains(corrected);
    }

}