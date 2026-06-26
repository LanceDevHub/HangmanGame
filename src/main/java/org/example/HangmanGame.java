package org.example;

import java.util.Scanner;


public class HangmanGame {
    private final WordGenerator wordGenerator= new WordGenerator();
    private final HangmanDrawer hangmanDrawer = new HangmanDrawer();
    private final Scanner scanner = new Scanner(System.in);

    private StringBuilder wordState;
    private int currentStage = 0;
    private boolean won = false;;
    private String randomWord;

    private boolean checkIfWon() {
        return !wordState.toString().contains("_");

    }

    private StringBuilder generateWordState() {
        StringBuilder wordState = new StringBuilder();
        int amountLetters = randomWord.length();
        wordState.repeat("_", amountLetters);
        return wordState;
    }

    private void guessIt() {
        int occurrences = 0;
        boolean pickedAgain = false;
        char guess;

        // Guess it
        System.out.print("\nWhats your guess?: ");
        guess = scanner.next().charAt(0);

        for (int i = 0; i < randomWord.length(); i++) {

            if (wordState.substring(i).contains(Character.toString(guess))) {
                pickedAgain = true;
                break;
            } else if (randomWord.charAt(i) == guess) {
                occurrences++;
                wordState.setCharAt(i, guess);
            }
        }

        if (occurrences == 0 && !pickedAgain) {
            currentStage++;
        }

        if (pickedAgain) {
            System.out.println("Letter included but you already picked it...\n");
        } else if (occurrences == 0) {
            System.out.println("Letter not included...\n");
        } else {
            System.out.println("Letter included!\n");
        }

    }


    public void start() {
        randomWord = wordGenerator.generateRandomWord();

        // Welcome Message
        System.out.println("========= Welcome to HANGMAN in Java =========");
        System.out.println("You will have 6 tries to find the unknown word");

        // print the random word - activate/deactivate for debug
        // System.out.println(randomWord);

        // Hidden word state
        wordState = generateWordState();

        while (currentStage < 6 && !won) {
            hangmanDrawer.printStage(currentStage);
            System.out.println("Word to guess: " + wordState);

            guessIt();
            won = checkIfWon();
        }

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
