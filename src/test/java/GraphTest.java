public class GraphTest {
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

        import java.util.*;

public class GraphTest {
    @Test
    public void testSCC() {
        List<List<Integer>> graph = new ArrayList<>();
        graph.add(Arrays.asList(1));
        graph.add(Arrays.asList(2));
        graph.add(Arrays.asList(0, 3));
        graph.add(Arrays.asList(4));
        graph.add(Arrays.asList(3));

        SCC scc = new SCC(graph);
        List<List<Integer>> components = scc.findSCC();
        assertEquals(3, components.size());
    }

    @Test
    public void testTopologicalSort() {
        List<List<Integer>> graph = new ArrayList<>();
        graph.add(Arrays.asList(1));
        graph.add(Arrays.asList(2));
        graph.add(new ArrayList<>());

        TopologicalSort topoSort = new TopologicalSort(graph);
        List<Integer> sortedOrder = topoSort.topologicalSort();
        assertTrue(sortedOrder.equals(Arrays.asList(0, 1, 2)) || sortedOrder.equals(Arrays.asList(1, 0, 2)) );
    }

    @Test
    public void testShortestPaths() {
        List<List<Integer>> graph = new ArrayList<>();
        graph.add(Arrays.asList(1, 2));
        graph.add(Arrays.asList(2));
        graph.add(new ArrayList<>());

        List<List<Integer>> weights = new ArrayList<>();
        weights.add(Arrays.asList(1, 2));
        weights.add(Arrays.asList(1));
        weights.add(new ArrayList<>());

        ShortestPaths sp = new ShortestPaths(graph, weights);
        int[] dist = sp.singleSourceShortestPath(0);
        assertEquals(0, dist[0]);
        assertEquals(1, dist[1]);
        assertEquals(2, dist[2]);
    }
}
