package Code;

public class Player {
    private String username;
    private int wins;
    private int losses;

    public Player(String username) {
        this.username = username;
        this.wins = 0;
        this.losses = 0;
    }

    public String getUsername() { return username; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }

    public void incrementWins() { this.wins += 1; }
    public void incrementLosses() { this.losses += 1; }
}