package org.example;

public class Drink implements Product {
    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public String getName() {
        return size.getLabel() + " " + flavor;
    }

    @Override
    public double getPrice() {
        return size.getPrice();
    }
}