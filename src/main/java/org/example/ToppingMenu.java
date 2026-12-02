package org.example;

import java.util.List;

public class ToppingMenu {

    public static final List<Topping> PRODUCE = List.of(
            new Topping("Tomato", 0.00),
            new Topping("Onions", 0.00),
            new Topping("Lettuce", 0.00),
            new Topping("Spinach", 0.00),
            new Topping("Banana Peppers", 0.00),
            new Topping("Pickles", 0.00),
            new Topping("Olives", 0.00),
            new Topping("Cucumbers", 0.00),
            new Topping("Jalapeños", 0.00),
            new Topping("Avocado", 1.50),
            new Topping("Bacon", 2.50)
    );

    public static final List<Topping> SAUCES = List.of(
            new Topping("Mayo", 0.00),
            new Topping("Mustard", 0.00),
            new Topping("Ranch", 0.00),
            new Topping("Hot Sauce", 0.00),
            new Topping("Balsamic Vinaigrette", 0.00),
            new Topping("Oil", 0.00),
            new Topping("Italian Dressing", 0.00),
            new Topping("Pesto", 0.00)
    );

    public static final List<Topping> CHEESES = List.of(
            new Topping("Cheddar", 0.00),
            new Topping("Monterey Jack", 0.00),
            new Topping("Provolone", 0.00),
            new Topping("Swiss", 0.00),
            new Topping("Pepper Jack", 0.00),
            new Topping("Mexican Sprinkle", 0.00),
            new Topping("Cream Cheese", 1.50)
    );
}