package org.example;

public enum PaymentMethod {
    CASH("Cash"),
    CARD("Card"),
    EBT("EBT");

    private final String label;

    PaymentMethod(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}