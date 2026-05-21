package Main;

public class TournamentManager {
    private Match[] matches;
    private int matchCount;
    private int nextMatchNumber;

    public TournamentManager() {
        matches = new Match[100];
        matchCount = 0;
        nextMatchNumber = 1;
    }

    public String generateMatchId() {
        String matchId;
        if (nextMatchNumber < 10) {
            matchId = "M00" + nextMatchNumber;
        } else if (nextMatchNumber < 100) {
            matchId = "M0" + nextMatchNumber;
        } else {
            matchId = "M" + nextMatchNumber;
        }
        nextMatchNumber = nextMatchNumber + 1;
        return matchId;
    }

    public boolean isMatchAlreadyScheduled(String username1, String username2) {
        boolean found = false;
        int i = 0;
        while (i < matchCount && !found) {
            if (matches[i].hasSamePlayers(username1, username2) && matches[i].isPending()) {
                found = true;
            }
            i = i + 1;
        }
        return found;
    }

    // Feature 2: Schedule a Match (Validates if registered players exist)
    public boolean addMatch(PlayerManager playerManager, String username1, String username2) {
        boolean added = false;
        String matchId;

        // 1. Validate if both players exist in the registration database
        if (!playerManager.playerExists(username1)) {
            System.out.println("Error: Player '" + username1 + "' does not exist.");
        } else if (!playerManager.playerExists(username2)) {
            System.out.println("Error: Player '" + username2 + "' does not exist.");
        } 
        // 2. Validate against self-matching
        else if (username1.equalsIgnoreCase(username2)) {
            System.out.println("Error: Players must be different.");
        } 
        // 3. Validate against duplicate active schedules
        else if (isMatchAlreadyScheduled(username1, username2)) {
            System.out.println("Error: Match already scheduled.");
        } 
        // 4. Validate fixed array capacity boundaries
        else if (matchCount >= matches.length) {
            System.out.println("Error: Match list is full.");
        } 
        // 5. Successful scheduling execution block
        else {
            matchId = generateMatchId();
            matches[matchCount] = new Match(matchId, username1, username2);
            matchCount = matchCount + 1;

            System.out.println("Match scheduled!");
            System.out.println("Match ID: " + matchId);
            System.out.println("Players: " + username1 + " vs " + username2);
            System.out.println("Status : Pending");
            added = true;
        }

        return added;
    }

    public void viewAllMatches() {
        System.out.println("--- All Matches ---");
        System.out.println("Match\tPlayer 1\tPlayer 2\tStatus");
        if (matchCount == 0) {
            System.out.println("No matches found.");
        } else {
            for (int i = 0; i < matchCount; i++) {
                matches[i].displayMatch();
            }
        }
    }

    // Getter method essential for white-box JUnit verification state checks
    public int getMatchCount() {
        return this.matchCount;
    }
}