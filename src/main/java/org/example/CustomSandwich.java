package org.example;

public class CustomSandwich extends Sandwich {
    private final SandwichType meat;
    private final boolean doubleMeat;
    private final boolean doubleCheese;

    public CustomSandwich(SandwichType meat, Bread bread, SandwichSize size,
                          boolean toasted, boolean doubleMeat, boolean doubleCheese) {
        super(SandwichType.CUSTOM, bread, size, toasted);
        this.meat = meat;
        this.doubleMeat = doubleMeat;
        this.doubleCheese = doubleCheese;
    }

    public SandwichType getMeat() {
        return meat;
    }

    public boolean hasDoubleMeat() {
        return doubleMeat;
    }

    public boolean hasDoubleCheese() {
        return doubleCheese;
    }

    @Override
    public String getName() {
        return getSize().getLabel() + " Custom (" + meat.getLabel() + ")";
    }

    @Override
    public double getPrice() {
        double multiplier = getSize().getPriceMultiplier();
        double price = meat.getFullSizePrice() * multiplier;
        if (doubleMeat) {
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