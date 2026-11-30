package org.example;

public class Main {
    public static void main(String[] args) {

        // Test 1: SandwichSize
        System.out.println(SandwichSize.NINE.getLabel());
        System.out.println(SandwichSize.NINE.getPriceMultiplier());

        // Test 2: Bread
        for (SandwichSize size : Bread.TORTILLA.getAllowedSizes()) {
            System.out.println(size.getLabel());
        }

        // Test 3: SandwichType price math
        double price = SandwichType.TURKEY.getFullSizePrice() * SandwichSize.NINE.getPriceMultiplier();
        System.out.println(price);
        System.out.println(SandwichType.PHILLY.getLabel());
    }
}