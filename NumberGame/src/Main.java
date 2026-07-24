import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RandomNumberGenerator generator = new RandomNumberGenerator(1, 100);
        ScoreBoard scoreBoard = new ScoreBoard();
        NumberGame numberGame = new NumberGame(scanner, generator, scoreBoard);
        numberGame.start();
        scanner.close();
    }
}
