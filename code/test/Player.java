package code.test;

public class Player {
    private String username;
    private int wins;
    private int losses;

    // Constructor: Each new player starts with 0 wins and 0 losses
    public Player(String username) {
        this.username = username;
        this.wins = 0;
        this.losses = 0;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementWins() {
        this.wins += 1;
    }

    public void incrementLosses() {
        this.losses += 1;
    }
}
