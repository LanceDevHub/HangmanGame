package org.example;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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
        if (word.toString().contains("_")) {
            return false;
        } else {
            return true;
        }

    }


    static void main() {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        StringBuilder wordState = new StringBuilder("");
        char guess;
        int currentStage = 0;
        boolean won = false;
        boolean pickedAgain = false;

        // All stages
        String[] hangmanStages = {STAGE0, STAGE1, STAGE2, STAGE3, STAGE4, STAGE5, STAGE6};

        // get a random word
        int amountWords = WORDS.length;
        int randomIdx = random.nextInt(0, amountWords);
        String randomWord = WORDS[randomIdx];

        // print the random word
        // System.out.println(randomWord);

        System.out.println("========= Welcome to HANGMAN in Java =========");
        System.out.println("You will have 6 tries to find the unknown word");

        // print the unknow word
        int amountLetters = randomWord.length();
        wordState.repeat("_", amountLetters);

        while (currentStage < 6 && !won) {


            System.out.println("Current stage:\n" + hangmanStages[currentStage]);
            System.out.println("Word to guess: " + wordState);


            // Guess it
            System.out.print("\nWhats your guess?: ");
            guess = scanner.next().charAt(0);

            // num of occurrences
            int occurrences = 0;
            for (int i = 0; i < randomWord.length(); i++) {

                if (wordState.substring(i).contains(Character.toString(guess))) {
                    pickedAgain = true;
                    break;
                } else if (randomWord.charAt(i) == guess) {
                    occurrences++;
                    wordState.setCharAt(i, guess);
                }
            }

            if (pickedAgain) {
                System.out.println("Letter included but you already picked it...\n");
                currentStage++;
                pickedAgain = false;
            } else if (occurrences == 0) {
                System.out.println("Letter not included...\n");
                currentStage++;
            } else {
                System.out.println("Letter included!\n");
            }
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
