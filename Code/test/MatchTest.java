package Code.test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MatchTest {

    private Match match;

    @BeforeEach
    public void setUp() {
        match = new Match("M001", "Alice", "Bob");
    }

    // Test constructor + getters + initial state
    @Test
    public void testConstructorAndGetters() {
        assertEquals("M001", match.getMatchId());
        assertEquals("Alice", match.getPlayer1Username());
        assertEquals("Bob", match.getPlayer2Username());
        assertEquals("Pending", match.getStatus());
        assertEquals("", match.getWinnerUsername());
    }

    // Test isPending()
    @Test
    public void testIsPending() {
        assertTrue(match.isPending());

        match.completeMatch("Alice");
        assertFalse(match.isPending());
    }

    // Test hasSamePlayers (same order)
    @Test
    public void testHasSamePlayersSameOrder() {
        assertTrue(match.hasSamePlayers("Alice", "Bob"));
    }

    // Test hasSamePlayers (reverse order)
    @Test
    public void testHasSamePlayersReverseOrder() {
        assertTrue(match.hasSamePlayers("Bob", "Alice"));
    }

    // Test hasSamePlayers (case insensitive)
    @Test
    public void testHasSamePlayersIgnoreCase() {
        assertTrue(match.hasSamePlayers("alice", "BOB"));
    }

    // Test completeMatch()
    @Test
    public void testCompleteMatch() {
        match.completeMatch("Alice");

        assertEquals("Alice", match.getWinnerUsername());
        assertEquals("Completed", match.getStatus());
    }

    // Test getLoserUsername when player1 wins
    @Test
    public void testGetLoserPlayer1Wins() {
        match.completeMatch("Alice");

        assertEquals("Bob", match.getLoserUsername());
    }

    // Test getLoserUsername when player2 wins
    @Test
    public void testGetLoserPlayer2Wins() {
        match.completeMatch("Bob");

        assertEquals("Alice", match.getLoserUsername());
    }

    // Test displayMatch (just ensure no crash)
    @Test
    public void testDisplayMatch() {
        assertDoesNotThrow(() -> match.displayMatch());
    }
}