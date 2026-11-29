import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean rematch = true;

        Hangman hangmanGame = null;

        do {
            String wordToGuess;
            int maxErrors;
            System.out.println("Insert the word to guess: ");
            wordToGuess = input.next();

            System.out.println("Insert max errors: ");
            maxErrors = input.nextInt();

            if (hangmanGame == null) {
                hangmanGame = new Hangman(wordToGuess, maxErrors);
            } else {
                hangmanGame.restartMatch(wordToGuess, maxErrors);
            }

            while (hangmanGame.checkGameStatus() == 0) {
                System.out.println("Insert a character: ");
                char attempt = input.next().charAt(0);
                hangmanGame.letterInWord(attempt);

                System.out.println("Word discovered: " + hangmanGame.getWordGuessed());
                System.out.println("Errors: " + hangmanGame.getActualError());
                System.out.println(hangmanGame.getHangmanStatus());

                if (hangmanGame.checkGameStatus() == 1) System.out.println("You win!");
                else if (hangmanGame.checkGameStatus() == -1) {
                    System.out.println("You lose!");
                    System.out.println("The word was " + hangmanGame.getWordToGuess());
                }
            }
            String newMatch;

            System.out.println("Do you want the rematch? Y(yes): ");
            newMatch = input.next();

            if (!newMatch.equalsIgnoreCase("Y")) rematch = false;

        } while (rematch);
    }
}
