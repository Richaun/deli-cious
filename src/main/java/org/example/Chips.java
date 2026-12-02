package org.example;

public class Chips implements Product {
    private final String type;

    public Chips(String type) {
        this.type = type;
    }

    @Override
    public String getName() {
        return type;
    }

    @Override
    public double getPrice() {
        return 1.75;
    }
}