package Code.test;
import Main.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player;

    @BeforeEach
    public void setUp() {
        player = new Player("ProGamer99");
    }

    @Test
    public void testPlayerInitialization() {
        assertEquals("ProGamer99", player.getUsername());
        assertEquals(0, player.getWins(), "Initial wins must be 0.");
        assertEquals(0, player.getLosses(), "Initial losses must be 0.");
    }

    @Test
    public void testIncrementWins() {
        player.incrementWins();
        assertEquals(1, player.getWins());
        assertEquals(0, player.getLosses());
        
        player.incrementWins();
        assertEquals(2, player.getWins());
    }

    @Test
    public void testIncrementLosses() {
        player.incrementLosses();
        assertEquals(0, player.getWins());
        assertEquals(1, player.getLosses());
        
        player.incrementLosses();
        assertEquals(2, player.getLosses());
    }
}
