package dev.enes.paritas.purchasingpower;

import dev.enes.paritas.purchasingpower.domain.PurchasingPowerCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PurchasingPowerConfiguration {

    @Bean
    public PurchasingPowerCalculator purchasingPowerCalculator(){
        return new PurchasingPowerCalculator();
    }
}
