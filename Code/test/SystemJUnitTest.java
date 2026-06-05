package Code;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import static org.junit.Assert.*;

public class SystemJUnitTest {

    // =========================
    // PLAYER TESTS
    // =========================

    @Test
    public void testPlayerCreation() {
        Player player = new Player("Tania");

        assertEquals("Tania", player.getUsername());
        assertEquals(0, player.getWins());
        assertEquals(0, player.getLosses());
    }

    @Test
    public void testIncrementWinsAndLosses() {
        Player player = new Player("Tania");

        player.incrementWins();
        player.incrementLosses();

        assertEquals(1, player.getWins());
        assertEquals(1, player.getLosses());
    }

    // =========================
    // PLAYER MANAGER TESTS
    // =========================

    @Test
    public void testRegisterValidPlayer() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tania");

        assertTrue(result);
        assertTrue(manager.playerExists("Tania"));
    }

    @Test
    public void testRejectDuplicatePlayer() {
        PlayerManager manager = new PlayerManager();

        manager.registerPlayer("Tania");

        boolean result = manager.registerPlayer("Tania");

        assertFalse(result);
    }

    @Test
    public void testRejectInvalidUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Ta@");

        assertFalse(result);
    }

    // =========================
    // MATCH TESTS
    // =========================

    @Test
    public void testMatchCreation() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertEquals("Pending", match.getStatus());
        assertTrue(match.isPending());
    }

    @Test
    public void testCompleteMatch() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        match.completeMatch("Tania");

        assertEquals("Completed", match.getStatus());
        assertEquals("Tania", match.getWinnerUsername());
        assertEquals("Aaseyah", match.getLoserUsername());
    }

    // =========================
    // TOURNAMENT MANAGER TESTS
    // =========================

    @Test
    public void testAddMatchSuccessfully() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        boolean result = tm.addMatch(pm, "Tania", "Aaseyah");

        assertTrue(result);
    }

    @Test
    public void testRejectSamePlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Tania");

        assertFalse(result);
    }

    @Test
    public void testRejectUnregisteredPlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Unknown");

        assertFalse(result);
    }

    @Test
    public void testRecordMatchResultSuccessfully() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        tm.addMatch(pm, "Tania", "Aaseyah");

        boolean result = tm.recordMatchResult(pm, "M001", "Tania");

        assertTrue(result);

        assertEquals(1, pm.getPlayerAt("Tania").getWins());
        assertEquals(1, pm.getPlayerAt("Aaseyah").getLosses());
    }

    // =========================
    // WHITEBOX: INTERNAL LOGIC & BOUNDARY TESTS
    // =========================

    @Test
    public void testRegistrationBoundaryConditions() {
        // Path Coverage: Testing the 'null' and 'empty' branches of registerPlayer
        assertFalse("Should reject null", pm.registerPlayer(null));
        assertFalse("Should reject empty string", pm.registerPlayer(""));
    }

    @Test
    public void testMatchLogicPathCoverage() {
        // Path Coverage: Testing the branch where match is null vs active
        // Record result for non-existent match ID
        assertFalse("Should reject non-existent match ID", 
            tm.recordMatchResult(pm, "NONEXISTENT", "Tania"));
    }

    @Test
    public void testStateTransitionLogic() {
        // Path Coverage: Testing the 'isPending' state logic
        pm.registerPlayer("P1");
        pm.registerPlayer("P2");
        tm.addMatch(pm, "P1", "P2");
        
        // Transition to complete
        tm.recordMatchResult(pm, "M001", "P1");
        
        // Attempt to record result for already completed match
        boolean result = tm.recordMatchResult(pm, "M001", "P2");
        assertFalse("Should not allow recording result for completed match", result);
    }

    @Test
    public void testRejectInvalidWinner() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");
        pm.registerPlayer("Promity");

        tm.addMatch(pm, "Tania", "Aaseyah");

        boolean result = tm.recordMatchResult(pm, "M001", "Promity");

        assertFalse(result);
    }

    @Test
    public void testRejectRecordingResultTwice() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        tm.addMatch(pm, "Tania", "Aaseyah");

        tm.recordMatchResult(pm, "M001", "Tania");

        boolean result = tm.recordMatchResult(pm, "M001", "Aaseyah");

        assertFalse(result);
    }
}