package Code;

public class TournamentManager {
    private Match[] matches;
    private int matchCount;
    private int nextMatchNumber;

    public TournamentManager() {
        this.matches = new Match[100];
        this.matchCount = 0;
        this.nextMatchNumber = 1;
    }

    // Zero-padding string builder
    private String generateMatchId() {
        String id = String.format("M%03d", nextMatchNumber);
        nextMatchNumber++;
        return id;
    }

    // Centered Private Helper: Reuses match linear search loop to eliminate duplication
    private Match findMatch(String matchId) {
        if (matchId == null) return null;
        for (int i = 0; i < matchCount; i++) {
            if (matches[i].getMatchId().equalsIgnoreCase(matchId.trim())) {
                return matches[i];
            }
        }
        return null;
    }

    public boolean isMatchAlreadyScheduled(String username1, String username2) {
        for (int i = 0; i < matchCount; i++) {
            if (matches[i].hasSamePlayers(username1, username2) && matches[i].isPending()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Feature 2: Schedule Match
     */
    public boolean addMatch(PlayerManager playerManager, String username1, String username2) {
        if (username1.equalsIgnoreCase(username2)) {
            System.out.println("Error: Players must be different.");
            return false;
        }
        if (!playerManager.playerExists(username1) || !playerManager.playerExists(username2)) {
            System.out.println("Error: One or both players are not registered in the system.");
            return false;
        }
        if (isMatchAlreadyScheduled(username1, username2)) {
            System.out.println("Error: Match already scheduled.");
            return false;
        }
        if (matchCount >= matches.length) {
            System.out.println("Error: Match list is full.");
            return false;
        }

        String matchId = generateMatchId();
        matches[matchCount] = new Match(matchId, username1, username2);
        matchCount++;

        System.out.println("Match scheduled successfully.");
        System.out.println("Match ID: " + matchId);
        return true;
    }

    /**
     * Feature 3: Record Match Result
     */
    public boolean recordMatchResult(PlayerManager playerManager, String matchId, String winnerUsername) {
        Match targetMatch = findMatch(matchId); // Reuse search helper

        if (targetMatch == null) {
            System.out.println("Error: Match ID '" + matchId + "' not found.");
            return false;
        }
        if (!targetMatch.isPending()) {
            System.out.println("Error: Results have already been recorded for this match.");
            return false;
        }

        String p1 = targetMatch.getPlayer1Username();
        String p2 = targetMatch.getPlayer2Username();

        if (!winnerUsername.equalsIgnoreCase(p1) && !winnerUsername.equalsIgnoreCase(p2)) {
            System.out.println("Error: Player '" + winnerUsername + "' is not a participant in match " + matchId + ".");
            return false;
        }

        targetMatch.completeMatch(winnerUsername);
        String loserUsername = targetMatch.getLoserUsername();

        // Fetches directly via optimized reference pointer without duplicate loops
        Player winnerObj = playerManager.getPlayerAt(winnerUsername);
        Player loserObj = playerManager.getPlayerAt(loserUsername);

        if (winnerObj != null && loserObj != null) {
            winnerObj.incrementWins();
            loserObj.incrementLosses();
            System.out.println("Match result updated successfully! Winner: " + winnerUsername);
            return true;
        }

        System.out.println("Error: Data mapping mapping mismatch.");
        return false;
    }

    public void viewAllMatches() {
        System.out.println("--- All Matches ---");
        System.out.printf("%-10s %-15s %-15s %-12s\n", "Match ID", "Player 1", "Player 2", "Status");
        System.out.println("----------------------------------------------------");

        if (matchCount == 0) {
            System.out.println("No matches found.");
            return;
        }
        for (int i = 0; i < matchCount; i++) {
            matches[i].displayMatch();
        }
    }

    /**
     * Feature 4: Display Sorted Leaderboard
     */
    public void viewLeaderboard(PlayerManager playerManager) {
        int count = playerManager.getPlayerCount();
        System.out.println("\n================= EPICARENA LEADERBOARD =================");
        
        if (count == 0) {
            System.out.println("No player registration records found to calculate rankings.");
            return;
        }

        Player[] sortedList = new Player[count];
        System.arraycopy(playerManager.getPlayers(), 0, sortedList, 0, count);

        // Sorting Logic (Wins descending, losses ascending break-tie tier)
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                boolean swapNeeded = false;

                if (sortedList[j].getWins() < sortedList[j + 1].getWins()) {
                    swapNeeded = true;
                } else if (sortedList[j].getWins() == sortedList[j + 1].getWins() && 
                           sortedList[j].getLosses() > sortedList[j + 1].getLosses()) {
                    swapNeeded = true;
                }

                if (swapNeeded) {
                    Player temp = sortedList[j];
                    sortedList[j] = sortedList[j + 1];
                    sortedList[j + 1] = temp;
                }
            }
        }

        System.out.printf("%-6s %-20s %-8s %-8s\n", "Rank", "Username", "Wins", "Losses");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-6d %-20s %-8d %-8d\n", 
                (i + 1), sortedList[i].getUsername(), sortedList[i].getWins(), sortedList[i].getLosses());
        }
    }
}