package dev.enes.paritas.purchasingpower.web;

import dev.enes.paritas.purchasingpower.application.PurchasingPowerService;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class PurchasingPowerController {

    private static final String COUNTRY_CODE = "[A-Z]{3}";

    private final PurchasingPowerService service;

    public PurchasingPowerController(PurchasingPowerService service) {
        this.service = service;
    }


    @GetMapping("/api/v1/purchasing-power")
    public PurchasingPowerResponse convert(
            @RequestParam
            @Positive(message = "amount must be positive")
            BigDecimal amount,

            @RequestParam
            @Pattern(regexp = COUNTRY_CODE, message = "from must be a three-letter uppercase code")
            String from,

            @RequestParam
            @Pattern(regexp = COUNTRY_CODE, message = "to must be a three-letter uppercase code")
            String to,

            @RequestParam
            int year
            ){

        BigDecimal equivalentAmount = service.convert(amount,from,to,year);
        return new PurchasingPowerResponse(amount, from, to, year, equivalentAmount);
    }
}
