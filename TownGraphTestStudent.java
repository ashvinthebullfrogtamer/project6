import static org.junit.*;
import java.util.*;

public class GraphTest {
    private Graph graph;
    private Town townA;
    private Town townB;
    private Town townC;

    @Before
    public void setUp() {
        graph = new Graph();
        townA = new Town("TownA");
        townB = new Town("TownB");
        townC = new Town("TownC");
        
        graph.addVertex(townA);
        graph.addVertex(townB);
        graph.addVertex(townC);
    }

    @Test
    public void testAddEdgeAndContains() {
        graph.addEdge(townA, townB, 5, "Road1");
        assertTrue(graph.containsEdge(townA, townB));
        assertEquals(1, graph.edgesOf(townA).size());
    }

    @Test
    public void testShortestPath() {
   
        graph.addEdge(townA, townB, 5, "Road1");
        graph.addEdge(townB, townC, 10, "Road2");
        
        ArrayList<String> path = graph.shortestPath(townA, townC);
        
        assertNotNull(path);
        assertFalse(path.isEmpty());
        assertEquals(2, path.size());
    }

    @Test
    public void testRemoveVertex() {
        graph.removeVertex(townA);
        assertFalse(graph.containsVertex(townA));
    }
}