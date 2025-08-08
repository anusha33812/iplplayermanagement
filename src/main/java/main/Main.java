package main;
import controller.PlayerController;
import model.Player;
import view.PlayerView;

public class Main {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        // Adding players
        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 640, 0));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 50, 20));
        controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Wicket-Keeper", 400, 0));

        // Display all players
        controller.displayAllPlayers();

        // Update stats
        controller.updatePlayerStats(1, 700, 0);

        // Display top scorer and wicket-taker
        controller.getTopScorer();
        controller.getTopWicketTaker();
    }
}
