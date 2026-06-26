package org.example;

import java.util.Scanner;


public class HangmanGame {
    // Helper classes for word generation, drawing the hangman and user input
    private final WordGenerator wordGenerator= new WordGenerator();
    private final HangmanDrawer hangmanDrawer = new HangmanDrawer();
    private final Scanner scanner = new Scanner(System.in);

    // Current game state
    private StringBuilder hiddenWord;
    private int currentStage = 0;
    private boolean won = false;
    private String randomWord;

    private boolean checkIfWon() {
        return !hiddenWord.toString().contains("_");

    }

    private StringBuilder generateWordState() {
        // Create a hidden version of the word (e.g. "apple" -> "_____")
        StringBuilder wordState = new StringBuilder();
        int amountLetters = randomWord.length();
        wordState.repeat("_", amountLetters);
        return wordState;
    }

    private void guessIt() {
        int occurrences = 0;
        boolean pickedAgain = false;
        char guess;

        // Ask the player for a letter
        System.out.print("\nWhats your guess?: ");
        guess = scanner.next().charAt(0);

        // Check whether the guessed letter is contained in the word
        for (int i = 0; i < randomWord.length(); i++) {

            if (hiddenWord.charAt(i) == guess) {
                pickedAgain = true;
                break;
            } else if (randomWord.charAt(i) == guess) {
                occurrences++;
                hiddenWord.setCharAt(i, guess);
            }
        }

        // Advance the hangman if the guess was incorrect
        if (occurrences == 0 && !pickedAgain) {
            currentStage++;
        }

        // Inform the player about the result of the guess
        if (pickedAgain) {
            System.out.println("Letter included but you already picked it...\n");
        } else if (occurrences == 0) {
            System.out.println("Letter not included...\n");
        } else {
            System.out.println("Letter included!\n");
        }

    }


    public void start() {
        // Select a random word for the current game
        randomWord = wordGenerator.generateRandomWord();

        // Print welcome message
        System.out.println("========= Welcome to HANGMAN in Java =========");
        System.out.println("You will have 6 tries to find the unknown word");

        // Uncomment for debugging
        // System.out.println(randomWord);

        // Create the hidden word (e.g. "______")
        hiddenWord = generateWordState();

        // Main game loop
        while (currentStage < 6 && !won) {
            hangmanDrawer.printStage(currentStage);
            System.out.println("Word to guess: " + hiddenWord);

            guessIt();
            won = checkIfWon();
        }

        // Print the final result
        if (!won) {
            System.out.println("Sorry you lost...");
            hangmanDrawer.printStage(currentStage);
            System.out.println("The word was: " + randomWord);
        } else {
            System.out.println("Good job. You won!");
            System.out.println("The word is: " + randomWord);
        }
    }

}
