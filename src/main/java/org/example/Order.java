package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Product> items = new ArrayList<>();
    private final LocalDateTime time;
    private PaymentMethod paymentMethod;
    private ReceiptOption receiptOption;

    public Order() {
        this.time = LocalDateTime.now();
    }

    public void addItem(Product item) {
        items.add(item);
    }

    public void removeItem(Product item) {
        items.remove(item);
    }

    public List<Product> getItems() {
        return List.copyOf(items);
    }

    public LocalDateTime getTime() {
        return time;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public ReceiptOption getReceiptOption() {
        return receiptOption;
    }

    public void setReceiptOption(ReceiptOption receiptOption) {
        this.receiptOption = receiptOption;
    }

    public double getTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public boolean isValid() {
        for (Product p : items) {
            if (p instanceof Sandwich) {
                return true;
            }
        }
        for (Product p : items) {
            if (p instanceof Chips || p instanceof Drink) {
                return true;
            }
        }
        return false;
    }
}