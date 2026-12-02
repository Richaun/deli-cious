package org.example;

public class CustomSandwich extends Sandwich {
    private final SandwichType meat;
    private final SandwichType secondMeat; // null if the customer didn't pick one
    private final boolean doubleCheese;

    public CustomSandwich(SandwichType meat, SandwichType secondMeat, Bread bread,
                          SandwichSize size, boolean toasted, boolean doubleCheese) {
        super(SandwichType.CUSTOM, bread, size, toasted);
        this.meat = meat;
        this.secondMeat = secondMeat;
        this.doubleCheese = doubleCheese;
    }

    public SandwichType getMeat() {
        return meat;
    }

    public SandwichType getSecondMeat() {
        return secondMeat;
    }

    public boolean hasDoubleCheese() {
        return doubleCheese;
    }

    @Override
    public String getName() {
        String meats = meat.getLabel();
        if (secondMeat != null) {
            meats += " + " + secondMeat.getLabel();
        }
        return getSize().getLabel() + " Custom (" + meats + ")";
    }

    @Override
    public double getPrice() {
        double multiplier = getSize().getPriceMultiplier();
        double price = meat.getFullSizePrice() * multiplier;
        if (secondMeat != null) {
            price += 3.00 * multiplier;
        }
        if (doubleCheese) {
            price += 1.50 * multiplier;
        }
        for (Topping t : getToppings()) {
            price += t.getExtraCharge();
        }
        return price;
    }
}