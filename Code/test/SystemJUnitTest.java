package Code;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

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