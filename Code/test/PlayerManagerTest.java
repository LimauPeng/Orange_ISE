package Code.test;
import Main.PlayerManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerManagerTest {

    private PlayerManager manager;

    @BeforeEach
    public void setUp() {
        manager = new PlayerManager();
    }

    @Test
    public void testRegisterPlayerSuccess() {
        assertTrue(manager.registerPlayer("Alpha"));
        assertEquals(1, manager.getPlayerCount());
        assertTrue(manager.playerExists("Alpha"));
    }

    @Test
    public void testRegisterPlayerFailEmptyOrNull() {
        assertFalse(manager.registerPlayer(""));
        assertFalse(manager.registerPlayer("   "));
        assertFalse(manager.registerPlayer(null));
        assertEquals(0, manager.getPlayerCount());
    }

    @Test
    public void testRegisterPlayerDuplicatePrevention() {
        manager.registerPlayer("Beta");
        
        // Test exact match duplicate
        assertFalse(manager.registerPlayer("Beta"), "Should reject exact username duplication.");
        // Test case-insensitive duplicate
        assertFalse(manager.registerPlayer("beta"), "Should reject case-insensitive username duplication.");
        assertEquals(1, manager.getPlayerCount());
    }

    @Test
    public void testPlayerExistsCaseInsensitive() {
        manager.registerPlayer("CyberShield");
        assertTrue(manager.playerExists("cybershield"));
        assertTrue(manager.playerExists("CYBERSHIELD"));
        assertFalse(manager.playerExists("UnknownPlayer"));
    }

    @Test
    public void testPlayerDatabaseFullBoundary() {
        // Fill database to max array limit of 100
        for (int i = 0; i < 100; i++) {
            assertTrue(manager.registerPlayer("User" + i));
        }
        // The 101st item must return false
        assertFalse(manager.registerPlayer("ExtraUser"), "Should prevent insertion when array boundary is breached.");
    }
}