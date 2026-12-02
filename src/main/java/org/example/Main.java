package org.example;

public class Main {
    public static void main(String[] args) {

        // Test 1: SandwichSize
        System.out.println("--- Test 1: SandwichSize ---");
        System.out.println(SandwichSize.NINE.getLabel());
        System.out.println(SandwichSize.NINE.getPriceMultiplier());

        // Test 2: Bread (change TORTILLA to FRENCH to test again)
        System.out.println("--- Test 2: Bread ---");
        for (SandwichSize size : Bread.TORTILLA.getAllowedSizes()) {
            System.out.println(size.getLabel());
        }

        // Test 3: SandwichType price math
        System.out.println("--- Test 3: SandwichType ---");
        double price = SandwichType.TURKEY.getFullSizePrice() * SandwichSize.NINE.getPriceMultiplier();
        System.out.println(price);
        System.out.println(SandwichType.PHILLY.getLabel());

        // Test 4: Topping
        System.out.println("--- Test 4: Topping ---");
        Topping avocado = new Topping("Avocado", 1.50);
        System.out.println(avocado.getName());
        System.out.println(avocado.getExtraCharge());

        // Test 5: ToppingMenu
        System.out.println("--- Test 5: ToppingMenu ---");
        System.out.println(ToppingMenu.PRODUCE.size());
        System.out.println(ToppingMenu.SAUCES.get(0).getName());
        System.out.println(ToppingMenu.CHEESES.get(6).getName());

        // Test 6: Chips
        System.out.println("--- Test 6: Chips ---");
        Product bag = new Chips("Cheetos Crunchy");
        System.out.println(bag.getName());
        System.out.println(bag.getPrice());

        // Test 7: DrinkSize
        System.out.println("--- Test 7: DrinkSize ---");
        System.out.println(DrinkSize.MEDIUM.getLabel());
        System.out.println(DrinkSize.MEDIUM.getPrice());

        // Test 8: Drink
        System.out.println("--- Test 8: Drink ---");
        Product cola = new Drink(DrinkSize.LARGE, "Coca-Cola");
        System.out.println(cola.getName());
        System.out.println(cola.getPrice());
    }
}