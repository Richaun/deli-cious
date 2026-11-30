package org.example;

public enum SandwichType {
    PASTRAMI("Pastrami & Cheese", 14.00),
    PHILLY("Philly Cheese Steak", 13.50),
    ROAST_BEEF("Roast Beef & Cheese", 12.50),
    CHICKEN("Chicken & Cheese", 12.00),
    TURKEY("Turkey & Cheese", 11.50),
    HAM("Ham & Cheese", 11.50),
    CUSTOM("Custom", 11.00),
    VEGGIE("Veggie", 10.00),
    BLT("BLT", 9.00),
    JUST_CHEESE("Just Cheese", 7.00),
    PBJ("PB&J", 6.50);

    private final String label;
    private final double fullSizePrice;

    SandwichType(String label, double fullSizePrice) {
        this.label = label;
        this.fullSizePrice = fullSizePrice;
    }

    public String getLabel() {
        return label;
    }

    public double getFullSizePrice() {
        return fullSizePrice;
    }
}