import java.util.Scanner;

public class Hangman {
    private String wordToGuess;
    private String wordGuessed;
    private int maxError;
    private int actualError;
    private String[] hangmanStatus;

    public Hangman(String WordToGuess, int maxError) {
        if (!WordToGuess.isEmpty()) this.wordToGuess = WordToGuess.toLowerCase();
        else this.wordToGuess = "hangman"; // default value if user put an empty string

        wordGuessed = "";

        for (int i = 0; i < wordToGuess.length(); ++i) wordGuessed += "_";

        if (maxError > 9) this.maxError = 9;
        else this.maxError = maxError;
        setHangmanStatus();

        actualError = 0;
    }

    public void setHangmanStatus() {
        hangmanStatus = new String[]{
                        // 0 error
                        "\n\n\n\n\n\n",

                        // 1 error
                        "     \n" +
                        "    \n" +
                        "    \n" +
                        "    \n" +
                        "    \n" +
                        "\n" +
                        " _____",

                        // 2 errors
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 3 errors
                        "____\n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 4 errors
                        "____\n" +
                        "|    |\n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 5 errors
                        " ____\n" +
                        "|/   |\n" +
                        "|   (_)\n" +
                        "|    \n" +
                        "|    \n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 6 errors
                        " ____\n" +
                        "|/   |\n" +
                        "|   (_)\n" +
                        "|    |\n" +
                        "|    |\n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 7 errors
                        " ____\n" +
                        "|/   |\n" +
                        "|   (_)\n" +
                        "|   \\|\n" +
                        "|    |\n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 8 errors
                        " ____\n" +
                        "|/   |\n" +
                        "|   (_)\n" +
                        "|   \\|/\n" +
                        "|    |\n" +
                        "|    \n" +
                        "|\n" +
                        "|_____",

                        // 9 errors
                        " ____\n" +
                        "|/   |\n" +
                        "|   (_)\n" +
                        "|   \\|/\n" +
                        "|    |\n" +
                        "|   / \\\n" +
                        "|\n" +
                        "|_____"
        };
    }

    public String getHangmanStatus() {
        return hangmanStatus[actualError];
    }

    public String getWordToGuess() {
        return wordToGuess;
    }

    public String getWordGuessed() {
        return wordGuessed;
    }

    public int getActualError() {
        return actualError;
    }

    public void letterInWord(char letter) {
        boolean letterFind = false;

        for (int i = 0; i < wordToGuess.length(); ++i) {
            if (wordToGuess.charAt(i) == letter) {
                wordGuessed = wordGuessed.substring(0, i) + letter + wordGuessed.substring(i + 1);
                letterFind = true;
            }
        }
        if (!letterFind) ++actualError;
    }

    public int checkGameStatus() {
        int gameStatus = 0; // 0 --> game not ended, 1 --> game ended on a win, -1 --> game ended on a lost
        if (actualError < maxError) {
            if (wordToGuess.equalsIgnoreCase(wordGuessed)) gameStatus = 1;
        }
        else gameStatus = -1;

        return gameStatus;
    }

    public void restartMatch(String newWord, int maxError) {
        if (!newWord.isEmpty()) wordToGuess = newWord.toLowerCase();
        else wordToGuess = "hangman"; // default value if user put an empty string

        wordGuessed = "";

        for (int i = 0; i < wordToGuess.length(); ++i) wordGuessed += "_";

        if (maxError > 9) this.maxError = 9;
        else this.maxError = maxError;

        actualError = 0;
    }
}
