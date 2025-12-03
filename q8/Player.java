public class Player {
    private String name;
    private int totalGames;
    private int gamesWon;
    private int topScore;

    public Player(String n) {
        name = n;
        totalGames = 0;
        gamesWon = 0;
        topScore = 9999;
    }

    public void update(boolean won, int guessesUsed) {
        totalGames++;

        if (won) {
            gamesWon++;

            if (guessesUsed < topScore) {
                topScore = guessesUsed;
            }
        }
    }

    public void printStats() {
        System.out.println("Player: " + name);
        System.out.println("Games Played: " + totalGames);
        System.out.println("Games Won: " + gamesWon);
        System.out.println("Best Score: " + topScore);
    }

    public String getName() {
        return name;
    }
}
