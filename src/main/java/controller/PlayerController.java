package controller;

import java.util.ArrayList;
import java.util.List;
import model.Player;
import view.PlayerView;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
        System.out.println("Player added: " + player.getName());
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.setRuns(runs);
                player.setWickets(wickets);
                System.out.println("Stats updated for: " + player.getName());
                return;
            }
        }
        System.out.println("Player not found.");
    }

    public void displayAllPlayers() {
        for (Player player : players) {
            view.displayPlayerDetails(player);
        }
    }

    public void getTopScorer() {
        Player topScorer = null;
        for (Player p : players) {
            if (topScorer == null || p.getRuns() > topScorer.getRuns()) {
                topScorer = p;
            }
        }
        if (topScorer != null) {
            System.out.println("Top Scorer:");
            view.displayPlayerDetails(topScorer);
        }
    }

    public void getTopWicketTaker() {
        Player topWicketTaker = null;
        for (Player p : players) {
            if (topWicketTaker == null || p.getWickets() > topWicketTaker.getWickets()) {
                topWicketTaker = p;
            }
        }
        if (topWicketTaker != null) {
            System.out.println("Top Wicket-Taker:");
            view.displayPlayerDetails(topWicketTaker);
        }
    }
}
