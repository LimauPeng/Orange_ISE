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
          // Remove extra spaces before and after username
        username = username.trim();

        // ===== YOUR PART =====
        // Validation: Username must be between 3 and 15 characters
        if (username.length() < 3 || username.length() > 15) {
            System.out.println("Error: Username must be between 3 and 15 characters.");
            return false;
        }

        // ===== YOUR PART =====
        // Validation: Username cannot contain spaces
        if (username.contains(" ")) {
            System.out.println("Error: Username cannot contain spaces.");
            return false;
        }

        // ===== YOUR PART =====
        // Validation: Username can only contain letters and numbers
        if (!username.matches("[a-zA-Z0-9]+")) {
            System.out.println("Error: Username can only contain letters and numbers.");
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
