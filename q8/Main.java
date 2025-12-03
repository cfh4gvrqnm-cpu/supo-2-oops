public class Main {
    public static void main(String[] args) {
        Difficulty easy = new Difficulty(1, 100, 10);
        Player p = new Player("a");
        Scoreboard s = new Scoreboard();

        GameController gc = new GameController(p, easy, s);
        gc.startGame();
    }
}
