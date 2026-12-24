package dev.enes.paritas.purchasingpower;

public class PppFactorNotFoundException extends RuntimeException {
    public PppFactorNotFoundException(String countryCode, int year) {
        super("No PPP factor found for " +countryCode + "in" + year);
    }
}
