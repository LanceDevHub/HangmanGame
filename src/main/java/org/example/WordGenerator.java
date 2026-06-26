package org.example;

import java.util.Random;

public class WordGenerator {
    // Random number generator used to select a word
    private final Random random = new Random();

    // List of possible words for the game
    private static final String[] WORDS = {
            "elephant",
            "computer",
            "mountain",
            "library",
            "chocolate",
            "airplane",
            "umbrella",
            "adventure",
            "treasure",
            "keyboard"
    };

    // Return a randomly selected word
    public String generateRandomWord() {
        int amountWords = WORDS.length;
        int randomIdx = random.nextInt(0, amountWords);
        return WORDS[randomIdx];
    }

}
