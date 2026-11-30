package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {System.out.println(SandwichSize.NINE.getLabel());
        System.out.println(SandwichSize.NINE.getPriceMultiplier());
        for (SandwichSize size : Bread.TORTILLA.getAllowedSizes()) {
            System.out.println(size.getLabel());
        }
    }
}