package dev.enes.paritas.purchasingpower.web;

import java.math.BigDecimal;

public record PurchasingPowerResponse(
        BigDecimal amount,
        String from,
        String to,
        int year,
        BigDecimal equivalentAmount
) {
}
