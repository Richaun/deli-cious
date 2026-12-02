package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);

    private static final String[] CHIP_TYPES = {
            "Lay's Classic",
            "Doritos Nacho Cheese",
            "Cheetos Crunchy",
            "Cheetos Flamin' Hot",
            "Ruffles",
            "Tostitos"
    };

    private static final String[] DRINK_FLAVORS = {
            "Coca-Cola",
            "Diet Coke",
            "Coke Zero",
            "Sprite",
            "Fanta Orange",
            "Barq's Root Beer"
    };

    private static final SandwichType[] CUSTOM_MEATS = {
            SandwichType.PASTRAMI, SandwichType.ROAST_BEEF, SandwichType.CHICKEN,
            SandwichType.TURKEY, SandwichType.HAM
    };

    // ---------- Home screen ----------

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== DELI-cious ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice = readInt("Choose: ", 0, 1);

            if (choice == 1) {
                orderScreen();
            } else {
                running = false;
            }
        }
        System.out.println("Goodbye!");
    }

    // ---------- Order screen ----------

    private void orderScreen() {
        Order order = new Order();
        boolean ordering = true;
        boolean completed = false;

        while (ordering) {
            showOrderSoFar(order);
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int choice = readInt("Choose: ", 0, 4);

            switch (choice) {
                case 1 -> addSandwichScreen(order);
                case 2 -> addDrinkScreen(order);
                case 3 -> addChipsScreen(order);
                case 4 -> {
                    if (checkoutScreen(order)) {
                        ordering = false;
                        completed = true;
                    }
                }
                case 0 -> ordering = false;
            }
        }
        if (!completed) {
            System.out.println("Order cancelled.");
        }
    }

    // ---------- Add Chips ----------

    private void addChipsScreen(Order order) {
        System.out.println("\n--- Add Chips ($1.75) ---");
        for (int i = 0; i < CHIP_TYPES.length; i++) {
            System.out.println((i + 1) + ") " + CHIP_TYPES[i]);
        }
        System.out.println("0) Back");

        int choice = readInt("Choose: ", 0, CHIP_TYPES.length);
        if (choice == 0) {
            return;
        }
        order.addItem(new Chips(CHIP_TYPES[choice - 1]));
    }

    // ---------- Add Drink ----------

    private void addDrinkScreen(Order order) {
        System.out.println("\n--- Add Drink: Size ---");
        DrinkSize[] sizes = DrinkSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ") " + sizes[i].getLabel()
                    + " ($" + String.format("%.2f", sizes[i].getPrice()) + ")");
        }
        System.out.println("0) Back");

        int sizeChoice = readInt("Choose: ", 0, sizes.length);
        if (sizeChoice == 0) {
            return;
        }

        System.out.println("\n--- Add Drink: Flavor ---");
        for (int i = 0; i < DRINK_FLAVORS.length; i++) {
            System.out.println((i + 1) + ") " + DRINK_FLAVORS[i]);
        }
        System.out.println("0) Back");

        int flavorChoice = readInt("Choose: ", 0, DRINK_FLAVORS.length);
        if (flavorChoice == 0) {
            return;
        }

        order.addItem(new Drink(sizes[sizeChoice - 1], DRINK_FLAVORS[flavorChoice - 1]));
    }

    // ---------- Add Sandwich ----------

    private boolean stepApplies(int step, SandwichType type) {
        if (step == 4 || step == 5) {
            return type == SandwichType.CUSTOM;
        }
        if (step == 6) {
            return type != SandwichType.PBJ && type != SandwichType.VEGGIE;
        }
        return true;
    }

    private void addSandwichScreen(Order order) {
        SandwichType type = null;
        Bread bread = null;
        SandwichSize size = null;
        boolean toasted = false;
        SandwichType meat = null;
        SandwichType secondMeat = null;
        boolean doubleCheese = false;
        List<Topping> cheeses = new ArrayList<>();
        List<Topping> produce = new ArrayList<>();
        List<Topping> sauces = new ArrayList<>();

        int step = 0;
        int direction = 1;

        while (step <= 8) {
            if (step < 0) {
                return; // backed out of the first screen
            }
            if (!stepApplies(step, type)) {
                step += direction;
                continue;
            }

            boolean back = false;

            switch (step) {
                case 0 -> {
                    System.out.println("\n--- Pick Your Sandwich (12\" / full price) ---");
                    SandwichType[] types = SandwichType.values();
                    for (int i = 0; i < types.length; i++) {
                        String price = types[i] == SandwichType.CUSTOM
                                ? "pick your own meat"
                                : "$" + String.format("%.2f", types[i].getFullSizePrice());
                        System.out.println((i + 1) + ") " + types[i].getLabel() + " (" + price + ")");
                    }
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, types.length);
                    if (c == 0) {
                        return;
                    }
                    type = types[c - 1];
                }
                case 1 -> {
                    System.out.println("\n--- Bread ---");
                    Bread[] breads = Bread.values();
                    for (int i = 0; i < breads.length; i++) {
                        System.out.println((i + 1) + ") " + breads[i].getLabel());
                    }
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, breads.length);
                    if (c == 0) {
                        back = true;
                    } else {
                        bread = breads[c - 1];
                    }
                }
                case 2 -> {
                    System.out.println("\n--- Size ---");
                    SandwichSize[] sizes = bread.getAllowedSizes();
                    for (int i = 0; i < sizes.length; i++) {
                        String price = "";
                        if (type != SandwichType.CUSTOM) {
                            double p = type.getFullSizePrice() * sizes[i].getPriceMultiplier();
                            price = " ($" + String.format("%.2f", p) + ")";
                        }
                        System.out.println((i + 1) + ") " + sizes[i].getLabel() + price);
                    }
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, sizes.length);
                    if (c == 0) {
                        back = true;
                    } else {
                        size = sizes[c - 1];
                    }
                }
                case 3 -> {
                    System.out.println("\n--- Toasted? ---");
                    System.out.println("1) Toasted");
                    System.out.println("2) Not toasted");
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, 2);
                    if (c == 0) {
                        back = true;
                    } else {
                        toasted = (c == 1);
                    }
                }
                case 4 -> {
                    System.out.println("\n--- Pick Your Meat ---");
                    for (int i = 0; i < CUSTOM_MEATS.length; i++) {
                        double p = CUSTOM_MEATS[i].getFullSizePrice() * size.getPriceMultiplier();
                        System.out.println((i + 1) + ") " + CUSTOM_MEATS[i].getLabel()
                                + " ($" + String.format("%.2f", p) + ")");
                    }
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, CUSTOM_MEATS.length);
                    if (c == 0) {
                        back = true;
                    } else {
                        meat = CUSTOM_MEATS[c - 1];
                    }
                }
                case 5 -> {
                    double addOn = 3.00 * size.getPriceMultiplier();
                    List<SandwichType> others = new ArrayList<>();
                    for (SandwichType m : CUSTOM_MEATS) {
                        if (m != meat) {
                            others.add(m);
                        }
                    }

                    System.out.println("\n--- Add a second meat? (+$" + String.format("%.2f", addOn) + ") ---");
                    System.out.println("1) No second meat");
                    for (int i = 0; i < others.size(); i++) {
                        System.out.println((i + 2) + ") " + others.get(i).getLabel());
                    }
                    System.out.println("0) Back");
                    int c = readInt("Choose: ", 0, others.size() + 1);
                    if (c == 0) {
                        back = true;
                    } else {
                        secondMeat = (c == 1) ? null : others.get(c - 2);

                        double cPrice = 1.50 * size.getPriceMultiplier();
                        System.out.println("\n--- Double cheese? (+$" + String.format("%.2f", cPrice) + ") ---");
                        System.out.println("1) Yes");
                        System.out.println("2) No");
                        doubleCheese = (readInt("Choose: ", 1, 2) == 1);
                    }
                }
                case 6 -> {
                    List<Topping> picked = pickMany("Cheese", ToppingMenu.CHEESES);
                    if (picked == null) {
                        back = true;
                    } else {
                        cheeses = picked;
                    }
                }
                case 7 -> {
                    List<Topping> produceMenu = new ArrayList<>(ToppingMenu.PRODUCE);
                    if (type == SandwichType.VEGGIE) {
                        produceMenu.removeIf(t -> t.getName().equals("Bacon"));
                    }
                    List<Topping> picked = pickMany("Produce", produceMenu);
                    if (picked == null) {
                        back = true;
                    } else {
                        produce = picked;
                    }
                }
                case 8 -> {
                    List<Topping> picked = pickMany("Sauce", ToppingMenu.SAUCES);
                    if (picked == null) {
                        back = true;
                    } else {
                        sauces = picked;
                    }
                }
            }

            if (back) {
                step--;
                direction = -1;
            } else {
                step++;
                direction = 1;
            }
        }

        // Build the finished sandwich
        Sandwich sandwich;
        if (type == SandwichType.CUSTOM) {
            sandwich = new CustomSandwich(meat, secondMeat, bread, size, toasted, doubleCheese);
        } else {
            sandwich = new Sandwich(type, bread, size, toasted);
        }

        if (type == SandwichType.BLT) {
            sandwich.addTopping(new Topping("Bacon", 0.00));
            sandwich.addTopping(new Topping("Lettuce", 0.00));
            sandwich.addTopping(new Topping("Tomato", 0.00));
        }

        for (Topping t : cheeses) {
            sandwich.addTopping(t);
        }
        for (Topping t : produce) {
            sandwich.addTopping(t);
        }
        for (Topping t : sauces) {
            sandwich.addTopping(t);
        }

        order.addItem(sandwich);
    }

    // Returns the picked toppings, an empty list for Skip, or null for Back.
    private List<Topping> pickMany(String title, List<Topping> menu) {
        while (true) {
            System.out.println("\n--- " + title + " ---");
            for (int i = 0; i < menu.size(); i++) {
                Topping t = menu.get(i);
                String extra = t.getExtraCharge() > 0
                        ? " (+$" + String.format("%.2f", t.getExtraCharge()) + ")" : "";
                System.out.println((i + 1) + ") " + t.getName() + extra);
            }
            System.out.println("S) Skip (none)");
            System.out.println("0) Back");
            System.out.print("Enter numbers separated by commas: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("s")) {
                return new ArrayList<>();
            }
            if (input.equals("0")) {
                return null;
            }

            List<Topping> picked = new ArrayList<>();
            boolean valid = true;
            for (String part : input.split(",")) {
                try {
                    int n = Integer.parseInt(part.trim());
                    if (n < 1 || n > menu.size()) {
                        valid = false;
                        break;
                    }
                    picked.add(menu.get(n - 1));
                } catch (NumberFormatException e) {
                    valid = false;
                    break;
                }
            }
            if (valid && !picked.isEmpty()) {
                return picked;
            }
            System.out.println("Please enter numbers from 1 to " + menu.size() + ", S to skip, or 0 to go back.");
        }
    }

    // ---------- Checkout ----------

    // Returns true if the order was completed or cancelled, false if sent back to edit.
    private boolean checkoutScreen(Order order) {
        if (!order.isValid()) {
            System.out.println("\nYour order is empty. Add a sandwich, chips, or a drink first.");
            return false;
        }

        System.out.println("\n=== Checkout ===");
        System.out.println(ReceiptWriter.buildReceipt(order));
        System.out.println("1) Confirm and pay");
        System.out.println("2) Cancel order");
        System.out.println("0) Back (keep editing)");
        int choice = readInt("Choose: ", 0, 2);

        if (choice == 0) {
            return false;
        }
        if (choice == 2) {
            System.out.println("Order cancelled.");
            return true; // leaves the order screen, back to home
        }

        PaymentMethod method = paymentScreen(order);
        if (method == null) {
            return false; // backed out of payment
        }
        order.setPaymentMethod(method);

        ReceiptOption option = receiptScreen();
        if (option == null) {
            return false;
        }
        order.setReceiptOption(option);

        ReceiptWriter.save(order);
        System.out.println("\nPayment complete. Receipt saved to the receipts folder.");
        System.out.println("Receipt choice: " + option.getLabel());
        if (option == ReceiptOption.TEXT || option == ReceiptOption.PRINT_AND_TEXT) {
            System.out.println("(Text receipt would be sent to the customer's phone.)");
        }
        if (option == ReceiptOption.EMAIL || option == ReceiptOption.PRINT_AND_EMAIL) {
            System.out.println("(Email receipt would be sent to the customer's email.)");
        }
        return true;
    }

    // Returns the payment method, or null if the customer backs out.
    private PaymentMethod paymentScreen(Order order) {
        while (true) {
            double total = order.getTotal();
            System.out.println("\n--- Payment (Total: $" + String.format("%.2f", total) + ") ---");
            PaymentMethod[] methods = PaymentMethod.values();
            for (int i = 0; i < methods.length; i++) {
                System.out.println((i + 1) + ") " + methods[i].getLabel());
            }
            System.out.println("0) Back");
            int choice = readInt("Choose: ", 0, methods.length);
            if (choice == 0) {
                return null;
            }

            PaymentMethod method = methods[choice - 1];
            if (method == PaymentMethod.CASH) {
                double given = readMoney("Cash given: $");
                if (given < total - 0.005) {
                    System.out.println("Not enough. Total is $" + String.format("%.2f", total) + ".");
                    continue;
                }
                System.out.println("Change due: $" + String.format("%.2f", given - total));
            } else {
                System.out.println(method.getLabel() + " payment approved.");
            }
            return method;
        }
    }

    // Returns the receipt option, or null if the customer backs out.
    private ReceiptOption receiptScreen() {
        System.out.println("\n--- Receipt ---");
        ReceiptOption[] options = ReceiptOption.values();
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i].getLabel());
        }
        System.out.println("0) Back");
        int choice = readInt("Choose: ", 0, options.length);
        if (choice == 0) {
            return null;
        }
        return options[choice - 1];
    }

    // ---------- Helpers ----------

    private void showOrderSoFar(Order order) {
        System.out.println("\n--- Your Order ---");
        if (order.getItems().isEmpty()) {
            System.out.println("(empty)");
        }
        for (Product p : order.getItems()) {
            System.out.println(p.getName() + "  $" + String.format("%.2f", p.getPrice()));
        }
        System.out.println("Total: $" + String.format("%.2f", order.getTotal()));
        System.out.println();
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    private double readMoney(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace("$", "");
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Please enter a dollar amount, like 20 or 20.00.");
        }
    }
}