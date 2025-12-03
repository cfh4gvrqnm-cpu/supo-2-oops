public class Scoreboard {
    private Player players;

    public void addPlayer(Player p) {
        players = p;
    }

    public void displayScores() {
        players.printStats();
    }
}
