package dev.enes.paritas.purchasingpower.application;

public class PppFactorNotFoundException extends RuntimeException {
    public PppFactorNotFoundException(String countryCode, int year) {
        super("No PPP factor found for " + countryCode + " in " + year);
    }
}
