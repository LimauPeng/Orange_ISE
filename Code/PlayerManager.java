package Code;

public class PlayerManager {
    private Player[] players;
    private int playerCount;

    public PlayerManager() {
        this.players = new Player[100]; // Matches array limit setup
        this.playerCount = 0;
    }

    // Feature 1: Register Player
    public boolean registerPlayer(String username) {
        // Validation: Check if username is empty or contains spaces
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be empty.");
            return false;
        }

        // Validation: Check if username is already taken (Case-Insensitive)
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getUsername().equalsIgnoreCase(username)) {
                System.out.println("Error: Username '" + username + "' is already taken. Please choose another name");
                return false;
            }
        }

        // Validation: Check array bounds limit
        if (playerCount >= players.length) {
            System.out.println("Error: Player database is full.");
            return false;
        }

        // If checks pass, save the new player
        players[playerCount] = new Player(username);
        playerCount++;
        System.out.println("Player '" + username + "' has been registered successfully!");
        return true;
    }

    // Helper method to verify if a player exists before scheduling a match
    public boolean playerExists(String username) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    // Getter for Rouyi's Leaderboard feature down the line
    public Player[] getPlayers() {
        return players;
    }

    public int getPlayerCount() {
        return playerCount;
    }
}
