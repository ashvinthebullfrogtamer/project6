import static org.junit.*;
import java.util.*;

public class TownGraphManagerTest {
    private TownGraphManager m;

    @Before
    public void setUp() {
        manager = new TownGraphManager();
    }

    @Test
    public void testAddTownAndRoad() {
        m.addTown("Silver spring");
        m.addTown("Rockville");
        m.addRoad("Silver Spring", "Rockville", 10, "i495");
        
        assertTrue(m.containsTown("Silver spring"));
        assertTrue(m.containsRoadConnection("Silver spring", "Rockville"));
        assertEquals("I-495", m.getRoad("Silver spring", "Rockville"));
    }

    @Test
    public void testGetAllTowns() {
        m.addTown("B");
        m.addTown("A");
        m.addTown("C");
        
        ArrayList<String> towns = m.allTowns();
        assertEquals("A", towns.get(0));
        assertEquals("B", towns.get(1));
        assertEquals("C", towns.get(2));
    }

    @Test
    public void testDeleteRoad() {
        m.addRoad("A", "B", 5, "road");
        assertTrue(m.containsRoadConnection("A", "B"));
        
        m.deleteRoadConnection("A", "B", "road");
        assertFalse(m.containsRoadConnection("A", "B"));
    }
}