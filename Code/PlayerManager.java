package Code;

public class PlayerManager {
    private Player[] players;
    private int playerCount;

    public PlayerManager() {
        this.players = new Player[100]; 
        this.playerCount = 0;
    }

    // Centered Private Helper: Reuses search loop logic to eliminate duplicate code blocks
    private int findPlayerIndex(String username) {
        if (username == null) return -1;
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getUsername().equalsIgnoreCase(username.trim())) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Feature 1: Register Player
     */
    public boolean registerPlayer(String username) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be empty.");
            return false;
        }
        
        username = username.trim();

        if (username.length() < 3 || username.length() > 15) {
            System.out.println("Error: Username must be between 3 and 15 characters.");
            return false;
        }

        // Implicitly rejects spaces, punctuation, and symbols in one single line
        if (!username.matches("[a-zA-Z0-9]+")) {
            System.out.println("Error: Username can only contain letters and numbers.");
            return false;
        }

        // Reuses helper method instead of writing another duplicate loop
        if (findPlayerIndex(username) != -1) {
            System.out.println("Error: Username '" + username + "' is already taken. Please choose another name");
            return false;
        }

        if (playerCount >= players.length) {
            System.out.println("Error: Player database is full.");
            return false;
        }

        players[playerCount] = new Player(username);
        playerCount++;
        System.out.println("Player '" + username + "' has been registered successfully!");
        return true;
    }

    public boolean playerExists(String username) {
        return findPlayerIndex(username) != -1;
    }

    // Used directly by TournamentManager to update records and display the leaderboard
    public Player getPlayerAt(String username) {
        int index = findPlayerIndex(username);
        return (index != -1) ? players[index] : null;
    }

    public Player[] getPlayers() { return players; }
    public int getPlayerCount() { return playerCount; }
}