package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final DateTimeFormatter FILE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String buildReceipt(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELI-cious Sandwiches\n");
        sb.append(order.getTime().format(DISPLAY_FORMAT)).append("\n");
        sb.append("------------------------------\n");

        for (Product p : order.getItems()) {
            sb.append(String.format("%-28s $%.2f%n", p.getName(), p.getPrice()));

            if (p instanceof Sandwich sandwich) {
                sb.append("   Bread: ").append(sandwich.getBread().getLabel()).append("\n");
                sb.append("   Toasted: ").append(sandwich.isToasted() ? "Yes" : "No").append("\n");
                for (Topping t : sandwich.getToppings()) {
                    if (t.getExtraCharge() > 0) {
                        sb.append(String.format("   + %s ($%.2f)%n", t.getName(), t.getExtraCharge()));
                    } else {
                        sb.append("   + ").append(t.getName()).append("\n");
                    }
                }
            }
        }

        sb.append("------------------------------\n");
        sb.append(String.format("%-28s $%.2f%n", "TOTAL", order.getTotal()));
        if (order.getPaymentMethod() != null) {
            sb.append("Paid with: ").append(order.getPaymentMethod().getLabel()).append("\n");
        }
        return sb.toString();
    }

    public static void save(Order order) {
        String fileName = order.getTime().format(FILE_FORMAT) + ".txt";
        Path folder = Path.of("receipts");
        try {
            Files.createDirectories(folder);
            Files.writeString(folder.resolve(fileName), buildReceipt(order));
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
        }
    }
}