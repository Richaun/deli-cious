package org.example;

public class Topping {
    private final String name;
    private final double extraCharge;

    public Topping(String name, double extraCharge) {
        this.name = name;
        this.extraCharge = extraCharge;
    }

    public String getName() {
        return name;
    }

    public double getExtraCharge() {
        return extraCharge;
    }
}