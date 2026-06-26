package org.example;

import java.util.Random;

public class WordGenerator {
    private final Random random = new Random();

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

    public String generateRandomWord() {
        int amountWords = WORDS.length;
        int randomIdx = random.nextInt(0, amountWords);
        return WORDS[randomIdx];
    }

}
