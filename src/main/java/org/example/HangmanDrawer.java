package org.example;

public class HangmanDrawer {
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
    private final String[] hangmanStages = {STAGE0, STAGE1, STAGE2, STAGE3, STAGE4, STAGE5, STAGE6};

    public void printStage(int stage) {
        System.out.println("Current stage:\n" + hangmanStages[stage]);
    }


}
