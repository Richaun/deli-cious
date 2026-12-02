package org.example;

import java.util.ArrayList;
import java.util.List;

public class Sandwich implements Product {
    private SandwichType type;
    private Bread bread;
    private SandwichSize size;
    private boolean toasted;
    private final List<Topping> toppings = new ArrayList<>();

    public Sandwich(SandwichType type, Bread bread, SandwichSize size, boolean toasted) {
        this.type = type;
        this.bread = bread;
        this.size = size;
        this.toasted = toasted;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    public List<Topping> getToppings() {
        return List.copyOf(toppings);
    }

    public SandwichType getType() {
        return type;
    }

    public Bread getBread() {
        return bread;
    }

    public SandwichSize getSize() {
        return size;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setBread(Bread bread) {
        this.bread = bread;
    }

    public void setSize(SandwichSize size) {
        this.size = size;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    @Override
    public String getName() {
        return size.getLabel() + " " + type.getLabel();
    }

    @Override
    public double getPrice() {
        double price = type.getFullSizePrice() * size.getPriceMultiplier();
        for (Topping t : toppings) {
            price += t.getExtraCharge();
        }
        return price;
    }
}