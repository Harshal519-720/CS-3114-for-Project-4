import student.TestCase;

/**
 * Tests the Graph class.
 *
 * @author Tvesa Soni
 * @author Harshal Kukkala
 * @version 12/06/2026
 */
public class GraphTest
    extends TestCase
{
    private Graph graph;

    /**
     * Creates a fresh graph before each test.
     */
    public void setUp()
    {
        graph = new Graph();
    }


    /**
     * Tests adding vertices.
     */
    public void testAddNode()
    {
        assertEquals(0, graph.addNode());
        assertEquals(1, graph.addNode());

        assertEquals(2, graph.getNodeCount());
        assertTrue(graph.isActive(0));
        assertTrue(graph.isActive(1));
    }


    /**
     * Tests adding an edge.
     */
    public void testAddEdge()
    {
        int artist = graph.addNode();
        int song = graph.addNode();

        graph.addEdge(artist, song);

        assertTrue(graph.hasEdge(artist, song));
        assertTrue(graph.hasEdge(song, artist));
    }


    /**
     * Tests removing a vertex and its edges.
     */
    public void testRemoveNode()
    {
        int artist = graph.addNode();
        int song = graph.addNode();

        graph.addEdge(artist, song);
        graph.removeNode(artist);

        assertFalse(graph.isActive(artist));
        assertTrue(graph.isActive(song));
        assertFalse(graph.hasEdge(artist, song));
        assertEquals(1, graph.getNodeCount());
    }


    /**
     * Tests connected components.
     */
    public void testComponents()
    {
        int first = graph.addNode();
        int second = graph.addNode();
        int third = graph.addNode();
        int fourth = graph.addNode();

        graph.addEdge(first, second);
        graph.addEdge(second, third);

        assertEquals(2, graph.getComponentCount());
        assertEquals(3, graph.getLargestComponentSize());

        graph.addEdge(third, fourth);

        assertEquals(1, graph.getComponentCount());
        assertEquals(4, graph.getLargestComponentSize());
    }


    /**
     * Tests an empty graph.
     */
    public void testEmptyGraph()
    {
        assertEquals(0, graph.getNodeCount());
        assertEquals(0, graph.getComponentCount());
        assertEquals(0, graph.getLargestComponentSize());
    }


    /**
     * Tests invalid and duplicate operations.
     */
    public void testExtraCases()
    {
        int first = graph.addNode();
        int second = graph.addNode();

        graph.addEdge(first, second);
        graph.addEdge(first, second);

        assertTrue(graph.hasEdge(first, second));

        graph.removeNode(first);
        graph.removeNode(first);

        assertFalse(graph.hasEdge(first, second));
        assertFalse(graph.isActive(-1));
        assertFalse(graph.isActive(100));
    }
}
