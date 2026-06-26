package org.example;

public class HangmanDrawer {
    // ASCII art representing each stage of the hangman
    private static final String STAGE0 = """
                  +---------+
                  |         |
                  |        \s
                  |        \s
                  |        \s
                  |        \s
                  |
              ____|____
            """;

    private static final String STAGE1 = """
                  +---------+
                  |         |
                  |         O
                  |        \s
                  |        \s
                  |        \s
                  |
              ____|____
            """;
    private static final String STAGE2 = """
                  +---------+
                  |         |
                  |         O
                  |         |
                  |         |
                  |        \s
                  |
              ____|____
            """;
    private static final String STAGE3 = """
                  +---------+
                  |         |
                  |         O
                  |        /|
                  |         |
                  |        \s
                  |
              ____|____
            
            """;
    private static final String STAGE4 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        \s
                  |
              ____|____
            """;
    private static final String STAGE5 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        /
                  |
              ____|____
            """;
    private static final String STAGE6 = """
                  +---------+
                  |         |
                  |         O
                  |        /|\\
                  |         |
                  |        / \\
                  |
              ____|____
            """;

    // Store all stages in order for easy access
    private static final String[] HANGMAN_STAGES = {STAGE0, STAGE1, STAGE2, STAGE3, STAGE4, STAGE5, STAGE6};

    // Print the current hangman stage
    public void printStage(int stage) {
        System.out.println("Current stage:\n" + HANGMAN_STAGES[stage]);
    }


}
