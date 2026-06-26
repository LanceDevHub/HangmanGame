package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {





    static boolean checkIfWon(StringBuilder word) {
        return !word.toString().contains("_");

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
        WordGenerator wordGenerator= new WordGenerator();
        HangmanDrawer hangmanDrawer = new HangmanDrawer();

        StringBuilder wordState;
        StringBuilder newWordState;
        char guess;
        int occurrences;
        String randomWord;
        int currentStage = 0;
        boolean won = false;
        boolean pickedAgain = false;
        // All stages
        // get a random word
        randomWord = wordGenerator.generateRandomWord(random);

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
            hangmanDrawer.printStage(currentStage);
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
            hangmanDrawer.printStage(currentStage);
            System.out.println("The word was: " + randomWord);
        } else {
            System.out.println("Good job. You won!");
            System.out.println("The word is: " + randomWord);
        }


    }
}
