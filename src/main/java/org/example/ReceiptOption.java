package org.example;

public enum ReceiptOption {
    PRINT("Print"),
    TEXT("Text"),
    EMAIL("Email"),
    PRINT_AND_TEXT("Print and Text"),
    PRINT_AND_EMAIL("Print and Email");

    private final String label;

    ReceiptOption(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}