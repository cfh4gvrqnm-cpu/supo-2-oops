import java.util.Objects;
import java.util.Scanner;

public class GameController {
    private Game game;
    private Player player;
    private Scoreboard scoreboard;

    public GameController(Player p, Difficulty d, Scoreboard s) {
        player = p;
        scoreboard = s;
        game = new Game(d);
    }

    public void startGame() {
        Scanner sc = new Scanner(System.in);
        scoreboard.addPlayer(player);

        while (true) {
            guess(sc);
            endGame();

            System.out.print("Play again? (y/n)");
            String choice = sc.nextLine();

            if (Objects.equals(choice, "n")) {
                break;
            }

            rematch();
        }

        scoreboard.displayScores();
    }

    public void guess(Scanner sc) {
        while (true) {
            System.out.print("Enter your guess: ");
            int g = Integer.parseInt(sc.nextLine());

            String result = game.makeGuess(g);
            System.out.println(result);

            if (result.equals("Correct!") || game.isGameOver()) {
                break;
            }
        }
    }

    public void endGame() {
        boolean fail = game.isGameOver();
        int used = game.getCurrGuesses();

        if (fail) {
            System.out.println("You failed");

        } else {
            System.out.println("You won");
        }

        player.update(!fail, used);
    }

    public void rematch() {
        game.reset();
    }
}
