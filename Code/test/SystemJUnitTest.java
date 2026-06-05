package Code;
<<<<<<< HEAD
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import static org.junit.Assert.*;
=======

/*
 * SystemJUnitTest.java
 *
 * This file contains JUnit test cases for the EpicArena Tournament Manager system.
 *
 * It follows the lab worksheet style:
 * - JUnit 4 imports
 * - @RunWith(JUnit4.class)
 * - @Before and @After setup/restore methods
 * - assertEquals, assertTrue, assertFalse
 * - ByteArrayOutputStream for testing printed output
 */
>>>>>>> f0a9a3652f230f13bc630bcd459d9a025beb3097

import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import static org.junit.Assert.*;
import java.io.*;

@RunWith(JUnit4.class)
public class SystemJUnitTest {

    /*
     * These variables are used for output testing.
     *
     * originalOut stores the normal System.out.
     * outputStream captures anything printed by the program.
     */
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    /*
     * This setup method runs before every test.
     *
     * It redirects System.out so we can check printed output,
     * similar to Worksheet 8 lab style.
     */
    @Before
    public void setup() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    /*
     * This restore method runs after every test.
     *
     * It returns System.out back to normal after each test.
     */
    @After
    public void restore() {
        System.setOut(originalOut);
    }

    // =========================================================
    // PLAYER TESTS
    // These tests check the Player class.
    // =========================================================

    /*
     * Test purpose:
     * Check that a new player is created correctly.
     *
     * Expected:
     * Username is saved.
     * Wins start at 0.
     * Losses start at 0.
     */
    @Test
    public void testPlayerCreation() {
        Player player = new Player("Tania");

        assertEquals("Tania", player.getUsername());
        assertEquals(0, player.getWins());
        assertEquals(0, player.getLosses());
    }

    /*
     * Test purpose:
     * Check that wins and losses increase correctly.
     *
     * Expected:
     * After one win and one loss, both values become 1.
     */
    @Test
    public void testIncrementWinsAndLosses() {
        Player player = new Player("Tania");

        player.incrementWins();
        player.incrementLosses();

        assertEquals(1, player.getWins());
        assertEquals(1, player.getLosses());
    }

    // =========================================================
    // PLAYER MANAGER TESTS
    // These tests check player registration and validation.
    // =========================================================

    /*
     * Equivalence Partitioning:
     * Valid username partition.
     *
     * Test data:
     * Username contains letters and numbers.
     *
     * Expected:
     * Player is registered successfully.
     */
    @Test
    public void testRegisterValidPlayer() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tania123");

        assertTrue(result);
        assertTrue(manager.playerExists("Tania123"));
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Boundary Value Analysis:
     * Minimum valid username length.
     *
     * Rule:
     * Username must be at least 3 characters.
     *
     * Test data:
     * "Tan" has 3 characters.
     *
     * Expected:
     * Registration succeeds.
     */
    @Test
    public void testRegisterMinimumLengthUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tan");

        assertTrue(result);
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Boundary Value Analysis:
     * Maximum valid username length.
     *
     * Rule:
     * Username must not be more than 15 characters.
     *
     * Test data:
     * "TaniaShaikh123" has 14 characters.
     *
     * Expected:
     * Registration succeeds.
     */
    @Test
    public void testRegisterMaximumLengthUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("TaniaShaikh123");

        assertTrue(result);
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Boundary Value Analysis:
     * Just below minimum username length.
     *
     * Test data:
     * "Ta" has 2 characters.
     *
     * Expected:
     * Registration fails.
     */
    @Test
    public void testRejectUsernameTooShort() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Ta");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Boundary Value Analysis:
     * Above maximum username length.
     *
     * Test data:
     * This username is longer than the allowed limit.
     *
     * Expected:
     * Registration fails.
     */
    @Test
    public void testRejectUsernameTooLong() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("TaniaShaikh12345");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Equivalence Partitioning:
     * Invalid empty username partition.
     *
     * Expected:
     * Empty username is rejected.
     */
    @Test
    public void testRejectEmptyUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Equivalence Partitioning:
     * Invalid symbol username partition.
     *
     * Rule:
     * Username can only contain letters and numbers.
     *
     * Test data:
     * "Tania@123" contains @.
     *
     * Expected:
     * Registration fails.
     */
    @Test
    public void testRejectUsernameWithSymbol() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tania@123");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Equivalence Partitioning:
     * Duplicate username partition.
     *
     * Expected:
     * First registration succeeds.
     * Second registration fails.
     */
    @Test
    public void testRejectDuplicatePlayer() {
        PlayerManager manager = new PlayerManager();

        manager.registerPlayer("Tania123");
        boolean result = manager.registerPlayer("Tania123");

        assertFalse(result);
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Test purpose:
     * Check that player search is case-insensitive.
     *
     * Expected:
     * "Tania123" and "tania123" are treated as the same player.
     */
    @Test
    public void testPlayerExistsCaseInsensitive() {
        PlayerManager manager = new PlayerManager();

        manager.registerPlayer("Tania123");

        assertTrue(manager.playerExists("tania123"));
    }

    // =========================================================
    // MATCH TESTS
    // These tests check the Match class.
    // =========================================================

    /*
     * Test purpose:
     * Check that a new match is created correctly.
     *
     * Expected:
     * Match ID is saved.
     * Player usernames are saved.
     * New match starts with Pending status.
     */
    @Test
    public void testMatchCreation() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertEquals("M001", match.getMatchId());
        assertEquals("Tania", match.getPlayer1Username());
        assertEquals("Aaseyah", match.getPlayer2Username());
        assertEquals("Pending", match.getStatus());
        assertTrue(match.isPending());
    }

    /*
     * Test purpose:
     * Check duplicate match detection with same player order.
     */
    @Test
    public void testSamePlayersSameOrder() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertTrue(match.hasSamePlayers("Tania", "Aaseyah"));
    }

    /*
     * Test purpose:
     * Check duplicate match detection with reversed player order.
     *
     * Expected:
     * Tania vs Aaseyah is the same as Aaseyah vs Tania.
     */
    @Test
    public void testSamePlayersReverseOrder() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertTrue(match.hasSamePlayers("Aaseyah", "Tania"));
    }

    /*
     * Test purpose:
     * Check that a match can be completed.
     *
     * Expected:
     * Status changes from Pending to Completed.
     * Winner is stored.
     * Loser is calculated correctly.
     */
    @Test
    public void testCompleteMatch() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        match.completeMatch("Tania");

        assertEquals("Completed", match.getStatus());
        assertEquals("Tania", match.getWinnerUsername());
        assertEquals("Aaseyah", match.getLoserUsername());
        assertFalse(match.isPending());
    }

    // =========================================================
    // TOURNAMENT MANAGER TESTS
    // These tests check scheduling matches and recording results.
    // =========================================================

    /*
     * Functional test:
     * Check that two registered players can be scheduled for a match.
     *
     * Expected:
     * Match is added.
     * Match count becomes 1.
     * First match ID is M001.
     */
    @Test
    public void testAddMatchSuccessfully() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        boolean result = tm.addMatch(pm, "Tania", "Aaseyah");

        assertTrue(result);
        assertEquals(1, tm.getMatchCount());
        assertEquals("M001", tm.getMatchAt(0).getMatchId());
    }

    /*
     * Equivalence Partitioning:
     * Invalid match partition.
     *
     * Rule:
     * A player cannot play against themselves.
     *
     * Expected:
     * Match is rejected.
     */
    @Test
    public void testRejectSamePlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Tania");

        assertFalse(result);
        assertEquals(0, tm.getMatchCount());
    }

    /*
     * Equivalence Partitioning:
     * Invalid unregistered player partition.
     *
     * Rule:
     * Both players must exist before scheduling.
     *
     * Expected:
     * Match is rejected.
     */
    @Test
    public void testRejectUnregisteredPlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Unknown");

        assertFalse(result);
        assertEquals(0, tm.getMatchCount());
    }

    /*
     * Logic test:
     * Check that the same pending match cannot be scheduled twice.
     *
     * Expected:
     * First match succeeds.
     * Duplicate match fails.
     */
    @Test
    public void testRejectDuplicatePendingMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        tm.addMatch(pm, "Tania", "Aaseyah");
        boolean result = tm.addMatch(pm, "Aaseyah", "Tania");

        assertFalse(result);
        assertEquals(1, tm.getMatchCount());
    }

    /*
     * Functional test:
     * Check that match result can be recorded.
     *
     * Expected:
     * Winner gets 1 win.
     * Loser gets 1 loss.
     * Match status becomes Completed.
     */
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
        assertEquals("Completed", tm.getMatchAt(0).getStatus());
    }

<<<<<<< HEAD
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

=======
    /*
     * Equivalence Partitioning:
     * Invalid match ID partition.
     *
     * Expected:
     * Result recording fails.
     * Original match remains Pending.
     */
    @Test
    public void testRejectInvalidMatchId() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");
        tm.addMatch(pm, "Tania", "Aaseyah");

        boolean result = tm.recordMatchResult(pm, "M999", "Tania");

        assertFalse(result);
        assertEquals("Pending", tm.getMatchAt(0).getStatus());
    }

    /*
     * Equivalence Partitioning:
     * Invalid winner partition.
     *
     * Rule:
     * Winner must be one of the two players in that match.
     *
     * Expected:
     * Result recording fails.
     * Match remains Pending.
     */
>>>>>>> f0a9a3652f230f13bc630bcd459d9a025beb3097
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
        assertEquals("Pending", tm.getMatchAt(0).getStatus());
    }

    /*
     * State/logic test:
     * Check that a completed match cannot be updated again.
     *
     * Expected:
     * Second recording is rejected.
     * Player scores do not change again.
     */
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
        assertEquals(1, pm.getPlayerAt("Tania").getWins());
        assertEquals(1, pm.getPlayerAt("Aaseyah").getLosses());
    }

    // =========================================================
    // OUTPUT TESTS
    // These tests check what the system prints on screen.
    // =========================================================

    /*
     * Output test:
     * Check that viewAllMatches() prints match details.
     *
     * This uses ByteArrayOutputStream to capture screen output.
     */
    @Test
    public void testViewAllMatchesOutput() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");
        tm.addMatch(pm, "Tania", "Aaseyah");

        outputStream.reset();

        tm.viewAllMatches();

        String output = outputStream.toString();

        assertTrue(output.contains("--- All Matches ---"));
        assertTrue(output.contains("M001"));
        assertTrue(output.contains("Tania"));
        assertTrue(output.contains("Aaseyah"));
        assertTrue(output.contains("Pending"));
    }

    /*
     * Output test:
     * Check that viewLeaderboard() prints leaderboard details.
     *
     * Expected:
     * Leaderboard heading appears.
     * Player names appear.
     */
    @Test
    public void testViewLeaderboardOutput() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        tm.addMatch(pm, "Tania", "Aaseyah");
        tm.recordMatchResult(pm, "M001", "Tania");

        outputStream.reset();

        tm.viewLeaderboard(pm);

        String output = outputStream.toString();

        assertTrue(output.contains("EPICARENA LEADERBOARD"));
        assertTrue(output.contains("Tania"));
        assertTrue(output.contains("Aaseyah"));
        assertTrue(output.contains("1"));
    }
}