public class Difficulty {
    private int minValue;
    private int maxValue;
    private int maxGuesses;

    public Difficulty(int min, int max, int guesses) {
        minValue = min;
        maxValue = max;
        maxGuesses = guesses;
    }

    public int getMinValue() {
        return minValue;
    }

    public int getMaxValue() {
        return maxValue;
    }

    public int getMaxGuesses() {
        return maxGuesses;
    }
}
