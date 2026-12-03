# DELI-cious

A console-based point-of-sale app for DELI-cious, a custom sandwich shop, written in Java. Customers build sandwiches step by step, add chips and drinks, check out, pay, and get a timestamped receipt saved to a file. This was my Capstone 2 project, built with object-oriented design.

## Main Features

- **Custom sandwiches:** 11 sandwich types, including Custom, BLT, Veggie, and Philly Cheese Steak
- **7 breads:** French, wheat, jalapeño roll, sliced wheat, sliced white, sliced garlic, and tortilla
- **Sizes depend on the bread:** rolls get 3", 6", 9", and 12", sliced bread gets half or full, and tortilla gets full only
- **Toasted or not toasted** on every sandwich
- **Multiple cheese, produce, and sauce picks,** or skip any of them
- **Custom sandwich:** pick a meat priced to match the regular sandwich, optionally add a second meat, and optionally double the cheese
- **Extra charges:** avocado, bacon, and cream cheese (bacon is hidden on the Veggie sandwich)
- **Chips and drinks:** Frito-Lay chips and Coca-Cola drinks in small, medium, and large
- **Back button** on every screen, so a mistake is easy to fix
- **Checkout:** shows every item, topping, and the total before paying
- **Payment:** cash (shows change due), card, or EBT
- **Receipt options:** print, text, email, print and text, or print and email
- **Receipt file** saved to the `receipts` folder for every completed order, named by date and time (example: `20261202-143022.txt`)
- **Order rule:** an order without a sandwich must include chips or a drink

## How to Run

1. Clone the repo:
   ```
   git clone https://github.com/Richaun/deli-cious.git
   ```
2. Open the project in IntelliJ IDEA (Java 16 or newer).
3. Run `Main.java`.
4. Use the numbered menus in the Run window. Type a number and press Enter.

Receipts are saved to a `receipts` folder in the project root after an order is confirmed and paid.

## Screens

1. **Home:** New Order or Exit
2. **Order:** Add Sandwich, Add Drink, Add Chips, Checkout, or Cancel Order
3. **Add Sandwich:** sandwich, bread, size, toasted, (Custom only: meat, second meat, double cheese), cheese, produce, sauce
4. **Add Drink:** size, then flavor
5. **Add Chips:** chip type
6. **Checkout:** order details and total, then Confirm or Cancel
7. **Payment and receipt:** payment method, then receipt option

package org.example;

public enum PaymentMethod {
    CASH("Cash"),
    CARD("Card"),
    EBT("EBT");

    private final String label;

    PaymentMethod(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

## Class Diagram

<!-- Add your exported diagram image here -->
![Class diagram](diagrams/class-diagram.png)

## How It's Built

| Class | What it does |
|---|---|
| `Main` | Launches the app |
| `UserInterface` | Runs every screen and reads user input |
| `Order` | Holds all products, calculates the total, checks the order is valid |
| `Product` (interface) | Anything sold has a name and a price |
| `Sandwich` | Implements `Product`; price is calculated each time it's asked |
| `CustomSandwich` | Extends `Sandwich`; adds the second meat and double cheese pricing |
| `Drink`, `Chips` | Implement `Product` |
| `Topping`, `ToppingMenu` | One topping (name and charge), and the full menu lists |
| `ReceiptWriter` | Builds the receipt text and saves it to a file |
| `SandwichSize`, `Bread`, `SandwichType`, `DrinkSize`, `PaymentMethod`, `ReceiptOption` | Enums for the fixed choices |
| `DevTests` | My numbered tests for checking each class |
