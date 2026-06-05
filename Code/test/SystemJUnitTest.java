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
 * JUnit 4 test file for EpicArena Tournament Management System.
 *
 * Testing methods used:
 * 1. Black Box Testing
 *    - Equivalence Partitioning (EP)
 *    - Boundary Value Analysis (BVA)
 *
 * 2. White Box Testing
 *    - Tests specific internal paths, branches, and conditions in the code.
 *
 * This follows the lab worksheet style:
 * - JUnit 4 imports
 * - @RunWith(JUnit4.class)
 * - @Before and @After
 * - assertEquals, assertTrue, assertFalse
 * - ByteArrayOutputStream for output testing
 */
>>>>>>> f0a9a3652f230f13bc630bcd459d9a025beb3097

import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import static org.junit.Assert.*;
import java.io.*;

@RunWith(JUnit4.class)
public class SystemJUnitTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    @Before
    public void setup() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @After
    public void restore() {
        System.setOut(originalOut);
    }

    // =========================================================
    // PLAYER TESTS
    // =========================================================

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the Player constructor path.
     *
     * Expected:
     * Username is stored correctly.
     * Wins and losses start at 0.
     */
    @Test
    public void testPlayerCreation() {
        Player player = new Player("Tania");

        assertEquals("Tania", player.getUsername());
        assertEquals(0, player.getWins());
        assertEquals(0, player.getLosses());
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the internal increment methods:
     * incrementWins()
     * incrementLosses()
     *
     * Expected:
     * Wins and losses increase by 1.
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
    // =========================================================

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Valid Partition:
     * Username contains letters and numbers.
     *
     * Test Data:
     * "Tania123"
     *
     * Expected:
     * Player registration succeeds.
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
     * Black Box Testing - Boundary Value Analysis (BVA)
     *
     * Boundary:
     * Minimum valid username length is 3 characters.
     *
     * Test Data:
     * "Tan"
     *
     * Expected:
     * Player registration succeeds.
     */
    @Test
    public void testRegisterMinimumLengthUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tan");

        assertTrue(result);
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Boundary Value Analysis (BVA)
     *
     * Boundary:
     * Maximum valid username length is 15 characters.
     *
     * Test Data:
     * "TaniaShaikh123"
     *
     * Expected:
     * Player registration succeeds.
     */
    @Test
    public void testRegisterMaximumLengthUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("TaniaShaikh123");

        assertTrue(result);
        assertEquals(1, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Boundary Value Analysis (BVA)
     *
     * Boundary:
     * Just below minimum valid length.
     *
     * Test Data:
     * "Ta" = 2 characters
     *
     * Expected:
     * Player registration fails.
     */
    @Test
    public void testRejectUsernameTooShort() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Ta");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Boundary Value Analysis (BVA)
     *
     * Boundary:
     * Above maximum valid username length.
     *
     * Test Data:
     * "TaniaShaikh12345"
     *
     * Expected:
     * Player registration fails.
     */
    @Test
    public void testRejectUsernameTooLong() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("TaniaShaikh12345");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Invalid Partition:
     * Empty username.
     *
     * Test Data:
     * ""
     *
     * Expected:
     * Player registration fails.
     */
    @Test
    public void testRejectEmptyUsername() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Invalid Partition:
     * Username contains symbols.
     *
     * Test Data:
     * "Tania@123"
     *
     * Expected:
     * Player registration fails.
     */
    @Test
    public void testRejectUsernameWithSymbol() {
        PlayerManager manager = new PlayerManager();

        boolean result = manager.registerPlayer("Tania@123");

        assertFalse(result);
        assertEquals(0, manager.getPlayerCount());
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Invalid Partition:
     * Duplicate username.
     *
     * Test Data:
     * Register "Tania123" twice.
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
     * White Box Testing
     *
     * Purpose:
     * Tests the internal search condition using equalsIgnoreCase().
     *
     * Path Tested:
     * Username exists but with different letter case.
     *
     * Expected:
     * playerExists() returns true.
     */
    @Test
    public void testPlayerExistsCaseInsensitive() {
        PlayerManager manager = new PlayerManager();

        manager.registerPlayer("Tania123");

        assertTrue(manager.playerExists("tania123"));
    }

    // =========================================================
    // MATCH TESTS
    // =========================================================

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the Match constructor path.
     *
     * Expected:
     * Match ID, player names, and Pending status are stored correctly.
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
     * White Box Testing
     *
     * Purpose:
     * Tests one path inside hasSamePlayers().
     *
     * Path Tested:
     * Same player order.
     */
    @Test
    public void testSamePlayersSameOrder() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertTrue(match.hasSamePlayers("Tania", "Aaseyah"));
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the second path inside hasSamePlayers().
     *
     * Path Tested:
     * Reverse player order.
     */
    @Test
    public void testSamePlayersReverseOrder() {
        Match match = new Match("M001", "Tania", "Aaseyah");

        assertTrue(match.hasSamePlayers("Aaseyah", "Tania"));
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests completeMatch() and getLoserUsername().
     *
     * Expected:
     * Match status becomes Completed.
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
    // =========================================================

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Valid Partition:
     * Both players exist and are different.
     *
     * Expected:
     * Match is scheduled successfully.
     */
    @Test
    public void testAddMatchSuccessfully() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        boolean result = tm.addMatch(pm, "Tania", "Aaseyah");

        assertTrue(result);

        outputStream.reset();
        tm.viewAllMatches();
        String output = outputStream.toString();

        assertTrue(output.contains("M001"));
        assertTrue(output.contains("Tania"));
        assertTrue(output.contains("Aaseyah"));
        assertTrue(output.contains("Pending"));
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Invalid Partition:
     * Same player is entered for both sides of the match.
     *
     * Expected:
     * Match scheduling fails.
     */
    @Test
    public void testRejectSamePlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Tania");

        assertFalse(result);

        outputStream.reset();
        tm.viewAllMatches();
        String output = outputStream.toString();

        assertTrue(output.contains("No matches found."));
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Invalid Partition:
     * One player is not registered.
     *
     * Expected:
     * Match scheduling fails.
     */
    @Test
    public void testRejectUnregisteredPlayerMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");

        boolean result = tm.addMatch(pm, "Tania", "Unknown");

        assertFalse(result);

        outputStream.reset();
        tm.viewAllMatches();
        String output = outputStream.toString();

        assertTrue(output.contains("No matches found."));
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the branch inside isMatchAlreadyScheduled().
     *
     * Path Tested:
     * The same pending match already exists.
     *
     * Expected:
     * Duplicate match is rejected.
     */
    @Test
    public void testRejectDuplicatePendingMatch() {
        PlayerManager pm = new PlayerManager();
        TournamentManager tm = new TournamentManager();

        pm.registerPlayer("Tania");
        pm.registerPlayer("Aaseyah");

        boolean firstResult = tm.addMatch(pm, "Tania", "Aaseyah");
        boolean secondResult = tm.addMatch(pm, "Aaseyah", "Tania");

        assertTrue(firstResult);
        assertFalse(secondResult);
    }

    /*
     * Black Box Testing - Equivalence Partitioning (EP)
     *
     * Valid Partition:
     * Match exists, match is pending, and winner is one of the participants.
     *
     * Expected:
     * Match result is recorded successfully.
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

        outputStream.reset();
        tm.viewAllMatches();
        String output = outputStream.toString();

        assertTrue(output.contains("Completed"));
        assertTrue(output.contains("Tania"));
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
     * White Box Testing
     *
     * Purpose:
     * Tests the branch:
     * if (targetMatch == null)
     *
     * Test Data:
     * Invalid match ID "M999"
     *
     * Expected:
     * recordMatchResult() returns false.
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
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the branch where winnerUsername is not player1 or player2.
     *
     * Expected:
     * recordMatchResult() returns false.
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
    }

    /*
     * White Box Testing
     *
     * Purpose:
     * Tests the branch:
     * if (!targetMatch.isPending())
     *
     * Path Tested:
     * Trying to record result again after the match is already completed.
     *
     * Expected:
     * Second result recording fails.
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
    // =========================================================

    /*
     * Black Box Testing - Output Testing
     *
     * Purpose:
     * Tests what the user sees when all matches are displayed.
     *
     * Expected:
     * Output contains match heading, match ID, player names, and status.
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
     * Black Box Testing - Output Testing
     *
     * Purpose:
     * Tests what the user sees when the leaderboard is displayed.
     *
     * Expected:
     * Output contains leaderboard heading and player names.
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