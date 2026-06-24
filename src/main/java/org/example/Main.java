package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {

    static final String STAGE0 = """
                  +---------+
                  |         |
                  |        \s
                  |        \s
                  |        \s
                  |        \s
                  |
              ____|____
            """;

    static final String STAGE1 = """
                  +---------+
                  |         |
                  |         O
                  |        \s
                  |        \s
                  |        \s
                  |
              ____|____
            """;
    static final String STAGE2 = """
                  +---------+
                  |         |
                  |         O
                  |         |
                  |         |
                  |        \s
                  |
              ____|____
            """;
    static final String STAGE3 = """
                  +---------+
                  |         |
                  |         O
                  |        /|
                  |         |
                  |        \s
                  |
              ____|____
            
            """;
    static final String STAGE4 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        \s
                  |
              ____|____
            """;
    static final String STAGE5 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        /
                  |
              ____|____
            """;
    static final String STAGE6 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        / \\
                  |
              ____|____
            """;

    static final String[] WORDS = {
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

    static boolean checkIfWon(StringBuilder word) {
        return !word.toString().contains("_");

    }

    static String generateRandomWord(Random random) {
        int amountWords = WORDS.length;
        int randomIdx = random.nextInt(0, amountWords);
        return WORDS[randomIdx];
    }

    static StringBuilder generateWordState(String word) {
        StringBuilder wordState = new StringBuilder();
        int amountLetters = word.length();
        wordState.repeat("_", amountLetters);
        return wordState;
    }

    static StringBuilder guessIt(String word, StringBuilder wordState, Scanner scanner) {
        // num of occurrences
        int occurrences = 0;
        boolean pickedAgain = false;
        char guess;
        StringBuilder newWordState = new StringBuilder(wordState.toString());

        // Guess it
        System.out.print("\nWhats your guess?: ");
        guess = scanner.next().charAt(0);

        // logic loop
        for (int i = 0; i < word.length(); i++) {

            if (wordState.substring(i).contains(Character.toString(guess))) {
                pickedAgain = true;
                break;
            } else if (word.charAt(i) == guess) {
                occurrences++;
                newWordState.setCharAt(i, guess);
            }
        }

        if (pickedAgain) {
            System.out.println("Letter included but you already picked it...\n");
        } else if (occurrences == 0) {
            System.out.println("Letter not included...\n");
        } else {
            System.out.println("Letter included!\n");
        }

        return newWordState;
    }


    static void main() {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        StringBuilder wordState;
        StringBuilder newWordState;
        char guess;
        int occurrences;
        String randomWord;
        int currentStage = 0;
        boolean won = false;
        boolean pickedAgain = false;
        // All stages
        String[] hangmanStages = {STAGE0, STAGE1, STAGE2, STAGE3, STAGE4, STAGE5, STAGE6};

        // get a random word
        randomWord = generateRandomWord(random);

        // print the random word - activate/deactivate for debug
        // System.out.println(randomWord);

        // Welcome Message
        System.out.println("========= Welcome to HANGMAN in Java =========");
        System.out.println("You will have 6 tries to find the unknown word");

        // Hidden word state
        wordState = generateWordState(randomWord);

        // Main loop
        while (currentStage < 6 && !won) {
            // Current state of Game
            System.out.println("Current stage:\n" + hangmanStages[currentStage]);
            System.out.println("Word to guess: " + wordState);

            newWordState = guessIt(randomWord, wordState, scanner);

            if (newWordState.toString().contentEquals(wordState)) {
                currentStage++;
            }

            wordState = newWordState;
            won = checkIfWon(wordState);
        }

        if (!won) {
            System.out.println("Sorry you lost...");
            System.out.println("The word was: " + randomWord);
        } else {
            System.out.println("Good job. You won!");
            System.out.println("The word is: " + randomWord);
        }


    }
}
