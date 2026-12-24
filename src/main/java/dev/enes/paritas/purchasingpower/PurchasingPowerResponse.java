package dev.enes.paritas.purchasingpower;

import java.math.BigDecimal;

public record PurchasingPowerResponse(
        BigDecimal amount,
        String from,
        String to,
        int year,
        BigDecimal equivalentAmount
) {
}
