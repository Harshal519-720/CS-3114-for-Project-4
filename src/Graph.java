import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Represents the artist/song graph using an adjacency list. Each active vertex
 * represents either an artist or a song.
 *
 * @author Tvesa Soni
 * @author Harshal Kukkala
 * @version 12/06/2026
 */
public class Graph
{
    private ArrayList<LinkedList<Integer>> adjacencyList;
    private ArrayList<Boolean> active;

    /**
     * Creates an empty graph.
     */
    public Graph()
    {
        adjacencyList = new ArrayList<LinkedList<Integer>>();
        active = new ArrayList<Boolean>();
    }


    /**
     * Adds a new vertex to the graph.
     *
     * @return the index of the new vertex
     */
    public int addNode()
    {
        adjacencyList.add(new LinkedList<Integer>());
        active.add(true);

        return adjacencyList.size() - 1;
    }


    /**
     * Adds an undirected edge between two vertices.
     *
     * @param first
     *            first vertex
     * @param second
     *            second vertex
     */
    public void addEdge(int first, int second)
    {
        if (!isActive(first) || !isActive(second))
        {
            return;
        }

        if (!adjacencyList.get(first).contains(second))
        {
            adjacencyList.get(first).add(second);
            adjacencyList.get(second).add(first);
        }
    }


    /**
     * Removes a vertex and all edges connected to it.
     *
     * @param node
     *            vertex to remove
     */
    public void removeNode(int node)
    {
        if (!isActive(node))
        {
            return;
        }

        LinkedList<Integer> neighbors =
            new LinkedList<Integer>(adjacencyList.get(node));

        for (int neighbor : neighbors)
        {
            adjacencyList.get(neighbor).remove(Integer.valueOf(node));
        }

        adjacencyList.get(node).clear();
        active.set(node, false);
    }


    /**
     * Determines whether a vertex currently exists in the graph.
     *
     * @param node
     *            vertex index
     * @return true if the vertex is active
     */
    public boolean isActive(int node)
    {
        return node >= 0 && node < active.size() && active.get(node);
    }


    /**
     * Determines whether two vertices have an edge between them.
     *
     * @param first
     *            first vertex
     * @param second
     *            second vertex
     * @return true if the edge exists
     */
    public boolean hasEdge(int first, int second)
    {
        if (!isActive(first) || !isActive(second))
        {
            return false;
        }

        return adjacencyList.get(first).contains(second);
    }


    /**
     * Returns the number of active vertices.
     *
     * @return number of active vertices
     */
    public int getNodeCount()
    {
        int count = 0;

        for (boolean exists : active)
        {
            if (exists)
            {
                count++;
            }
        }

        return count;
    }


    /**
     * Returns the number of connected components in the graph.
     *
     * @return number of connected components
     */
    public int getComponentCount()
    {
        int[] parent = buildUnionFind();
        int count = 0;

        for (int i = 0; i < parent.length; i++)
        {
            if (isActive(i) && find(parent, i) == i)
            {
                count++;
            }
        }

        return count;
    }


    /**
     * Returns the number of vertices in the largest connected component.
     *
     * @return size of the largest component
     */
    public int getLargestComponentSize()
    {
        int[] parent = buildUnionFind();
        int[] sizes = new int[parent.length];
        int largest = 0;

        for (int i = 0; i < parent.length; i++)
        {
            if (isActive(i))
            {
                int root = find(parent, i);
                sizes[root]++;

                if (sizes[root] > largest)
                {
                    largest = sizes[root];
                }
            }
        }

        return largest;
    }


    /**
     * Creates the Union/FIND structure for the current graph.
     *
     * @return parent array representing the components
     */
    private int[] buildUnionFind()
    {
        int[] parent = new int[adjacencyList.size()];

        for (int i = 0; i < parent.length; i++)
        {
            parent[i] = i;
        }

        for (int i = 0; i < adjacencyList.size(); i++)
        {
            if (isActive(i))
            {
                for (int neighbor : adjacencyList.get(i))
                {
                    if (isActive(neighbor))
                    {
                        union(parent, i, neighbor);
                    }
                }
            }
        }

        return parent;
    }


    /**
     * Finds the representative for a Union/FIND set.
     *
     * @param parent
     *            parent array
     * @param node
     *            vertex being searched
     * @return representative vertex
     */
    private int find(int[] parent, int node)
    {
        if (parent[node] != node)
        {
            parent[node] = find(parent, parent[node]);
        }

        return parent[node];
    }


    /**
     * Combines two Union/FIND sets.
     *
     * @param parent
     *            parent array
     * @param first
     *            first vertex
     * @param second
     *            second vertex
     */
    private void union(int[] parent, int first, int second)
    {
        int firstRoot = find(parent, first);
        int secondRoot = find(parent, second);

        if (firstRoot != secondRoot)
        {
            parent[secondRoot] = firstRoot;
        }
    }
}
