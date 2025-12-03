import java.util.Random;

public class Game {
    private int target;
    private int maxGuesses;
    private int currGuesses;
    private Difficulty difficulty;

    public Game(Difficulty d) {
        difficulty = d;
        maxGuesses = d.getMaxGuesses();
        reset();
    }

    public void reset() {
        Random r = new Random();
        target = r.nextInt(difficulty.getMaxValue() - difficulty.getMinValue() + 1)
                + difficulty.getMinValue();
        currGuesses = 0;
    }

    public String makeGuess(int guess) {
        currGuesses++;

        if (guess < target) {
            return "Higher";
        }
        if (guess > target) {
            return "Lower";
        }
        return "Correct!";
    }

    public boolean isGameOver() {
        return currGuesses >= maxGuesses;
    }

    public int getCurrGuesses() {
        return currGuesses;
    }
}
