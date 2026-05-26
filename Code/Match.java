package Code;

public class Match {
    private String matchId;
    private String player1Username;
    private String player2Username;
    private String status; 
    private String winnerUsername; 

    public Match(String inMatchId, String inPlayer1Username, String inPlayer2Username) {
        this.matchId = inMatchId;
        this.player1Username = inPlayer1Username;
        this.player2Username = inPlayer2Username;
        this.status = "Pending";
        this.winnerUsername = "";
    }

    public String getMatchId() { return matchId; }
    public String getPlayer1Username() { return player1Username; }
    public String getPlayer2Username() { return player2Username; }
    public String getStatus() { return status; }
    public String getWinnerUsername() { return winnerUsername; }

    public boolean isPending() { 
        return status.equalsIgnoreCase("Pending"); 
    }

    public boolean hasSamePlayers(String username1, String username2) {
        return (player1Username.equalsIgnoreCase(username1) && player2Username.equalsIgnoreCase(username2)) ||
               (player1Username.equalsIgnoreCase(username2) && player2Username.equalsIgnoreCase(username1));
    }

    public void completeMatch(String inWinnerUsername) {
        this.winnerUsername = inWinnerUsername;
        this.status = "Completed";
    }

    public String getLoserUsername() {
        return winnerUsername.equalsIgnoreCase(player1Username) ? player2Username : player1Username;
    }

    public void displayMatch() {
        String winnerDisplay = isPending() ? "None" : winnerUsername;
        System.out.printf("%-10s %-15s %-15s %-12s (Winner: %s)\n", 
            matchId, player1Username, player2Username, status, winnerDisplay);
    }
}