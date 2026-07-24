import java.util.Scanner;

public class NumberGame {
    private static final int MAX_ATTEMPTS = 5;
    private final Scanner scanner;
    private final RandomNumberGenerator generator;
    private final ScoreBoard scoreBoard;

    public NumberGame(Scanner scanner, RandomNumberGenerator generator, ScoreBoard scoreBoard) {
        this.scanner = scanner;
        this.generator = generator;
        this.scoreBoard = scoreBoard;
    }

    public void start() {
        printHeader();
        boolean playAgain = true;

        while (playAgain) {
            int target = generator.generate();
            printRoundIntro();
            boolean roundWon = playRound(target);

            if (roundWon) {
                scoreBoard.recordWin();
                System.out.println(ConsoleColors.GREEN + "\n🎉 Congratulations! You guessed the number." + ConsoleColors.RESET);
            } else {
                scoreBoard.recordLoss();
                System.out.println(ConsoleColors.RED + "\nGame over. The number was " + target + "." + ConsoleColors.RESET);
            }

            playAgain = askPlayAgain();
        }

        System.out.println(ConsoleColors.CYAN + "\nFinal score: " + scoreBoard.getFinalScore() + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + "Thanks for playing!" + ConsoleColors.RESET);
    }

    private void printHeader() {
        System.out.println(ConsoleColors.BG_PURPLE + ConsoleColors.WHITE + "========================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BG_PURPLE + ConsoleColors.WHITE + "        Welcome to the Number Game!      " + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BG_PURPLE + ConsoleColors.WHITE + "========================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN + "Guess the number between 1 and 100. You have " + MAX_ATTEMPTS + " attempts per round." + ConsoleColors.RESET);
        System.out.println();
    }

    private void printRoundIntro() {
        System.out.println(ConsoleColors.YELLOW + "\n--- New Round ---" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN + "I have picked a number between 1 and 100. Try to guess it!" + ConsoleColors.RESET);
    }

    private boolean playRound(int target) {
        int attemptsLeft = MAX_ATTEMPTS;

        while (attemptsLeft > 0) {
            System.out.print(ConsoleColors.BLUE + "Enter your guess: " + ConsoleColors.RESET);
            int guess = readGuess();

            if (guess == target) {
                return true;
            }

            attemptsLeft--;
            if (guess < target) {
                System.out.println(ConsoleColors.YELLOW + "Too low." + ConsoleColors.RESET);
            } else {
                System.out.println(ConsoleColors.YELLOW + "Too high." + ConsoleColors.RESET);
            }

            if (attemptsLeft > 0) {
                System.out.println(ConsoleColors.PURPLE + "Attempts left: " + attemptsLeft + ConsoleColors.RESET);
            }
        }

        return false;
    }

    private int readGuess() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int guess = Integer.parseInt(input);
                if (guess >= 1 && guess <= 100) {
                    return guess;
                }
                System.out.print(ConsoleColors.RED + "Please enter a number between 1 and 100: " + ConsoleColors.RESET);
            } catch (NumberFormatException e) {
                System.out.print(ConsoleColors.RED + "Invalid input. Enter a number: " + ConsoleColors.RESET);
            }
        }
    }

    private boolean askPlayAgain() {
        System.out.print(ConsoleColors.GREEN + "Play again? (y/n): " + ConsoleColors.RESET);
        String input = scanner.nextLine().trim().toLowerCase();
        return input.startsWith("y");
    }
}
