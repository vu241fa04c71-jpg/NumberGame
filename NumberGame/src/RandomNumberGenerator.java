import java.util.Random;

public class RandomNumberGenerator {
    private final Random random;
    private final int min;
    private final int max;

    public RandomNumberGenerator(int min, int max) {
        this.random = new Random();
        this.min = min;
        this.max = max;
    }

    public int generate() {
        return random.nextInt(max - min + 1) + min;
    }
}
