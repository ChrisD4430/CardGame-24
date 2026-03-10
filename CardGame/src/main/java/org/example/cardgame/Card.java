package org.example.cardgame;

public class Card {
    private final int value;
    private final String suit;
    private final String imageName;

    public Card(int value, String suit) {
        this.suit = suit;

        // Face cards count as 10
        int actualValue = switch (value) {
            case 11, 12, 13 -> 10;  // Jack, Queen, King
            default -> value;       // Ace = 1, others unchanged
        };

        this.value = actualValue;

        // Image names still use face-card words
        String name = switch (value) {
            case 1 -> "ace";
            case 11 -> "jack";
            case 12 -> "queen";
            case 13 -> "king";
            default -> String.valueOf(value);
        };

        this.imageName = name + "_of_" + suit + ".png";
    }

    public int getValue() {
        return value;
    }

    public String getImageName() {
        return imageName;
    }

    @Override
    public String toString() {
        return value + " of " + suit;
    }
}