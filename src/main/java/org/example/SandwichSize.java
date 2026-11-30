package org.example;

public enum SandwichSize {
    THREE("3\"", 0.25),
    SIX("6\"", 0.50),
    NINE("9\"", 0.75),
    TWELVE("12\"", 1.00),
    HALF("Half", 0.50),
    FULL("Full", 1.00);

    private final String label;
    private final double priceMultiplier;

    SandwichSize(String label, double priceMultiplier) {
        this.label = label;
        this.priceMultiplier = priceMultiplier;
    }

    public String getLabel() {
        return label;
    }

    public double getPriceMultiplier() {
        return priceMultiplier;
    }
}