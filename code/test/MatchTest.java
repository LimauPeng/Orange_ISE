package Main;

import Main.Match;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MatchTest {

    private Match match;

    @BeforeEach
    public void setUp() {
        match = new Match("M001", "Ali", "Ben");
    }

    @Test
    public void testMatchConstructorAndGetters() {
        assertEquals("M001", match.getMatchId());
        assertEquals("Ali", match.getPlayer1Username());
        assertEquals("Ben", match.getPlayer2Username());
        assertEquals("Pending", match.getStatus());
        assertEquals("", match.getWinnerUsername());
    }

    @Test
    public void testIsPendingStateChanges() {
        assertTrue(match.isPending());
        match.completeMatch("Ali");
        assertFalse(match.isPending());
    }

    @Test
    public void testHasSamePlayersPermutations() {
        // Exact matching pairs
        assertTrue(match.hasSamePlayers("Ali", "Ben"));
        // Reversed matching pairs
        assertTrue(match.hasSamePlayers("Ben", "Ali"));
        // Case insensitive combinations
        assertTrue(match.hasSamePlayers("ALI", "ben"));
        // Mismatch pairs
        assertFalse(match.hasSamePlayers("Ali", "Charlie"));
    }

    @Test
    public void testCompleteMatchOutcome() {
        match.completeMatch("Ali");
        assertEquals("Completed", match.getStatus());
        assertEquals("Ali", match.getWinnerUsername());
    }

    @Test
    public void testGetLoserUsernameFlows() {
        // Scenario 1: Player 1 wins
        match.completeMatch("Ali");
        assertEquals("Ben", match.getLoserUsername());

        // Scenario 2: Player 2 wins
        Match reverseMatch = new Match("M002", "Ali", "Ben");
        reverseMatch.completeMatch("Ben");
        assertEquals("Ali", reverseMatch.getLoserUsername());
    }
}