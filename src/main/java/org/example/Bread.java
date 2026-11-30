package org.example;

public enum Bread {
    FRENCH("French", SandwichSize.THREE, SandwichSize.SIX, SandwichSize.NINE, SandwichSize.TWELVE),
    WHEAT("Wheat", SandwichSize.THREE, SandwichSize.SIX, SandwichSize.NINE, SandwichSize.TWELVE),
    JALAPENO_ROLL("Jalapeño Roll", SandwichSize.THREE, SandwichSize.SIX, SandwichSize.NINE, SandwichSize.TWELVE),
    SLICED_WHEAT("Sliced Wheat", SandwichSize.HALF, SandwichSize.FULL),
    SLICED_WHITE("Sliced White", SandwichSize.HALF, SandwichSize.FULL),
    SLICED_GARLIC("Sliced Garlic", SandwichSize.HALF, SandwichSize.FULL),
    TORTILLA("Tortilla", SandwichSize.FULL);

    private final String label;
    private final SandwichSize[] allowedSizes;

    Bread(String label, SandwichSize... allowedSizes) {
        this.label = label;
        this.allowedSizes = allowedSizes;
    }

    public String getLabel() {
        return label;
    }

    public SandwichSize[] getAllowedSizes() {
        return allowedSizes;
    }
}