import java.util.*;

public class ShortestPaths {
    private List<List<Integer>> graph;
    private List<List<Integer>> weights;
    private int[] dist;

    public ShortestPaths(List<List<Integer>> graph, List<List<Integer>> weights) {
        this.graph = graph;
        this.weights = weights;
    }

    public int[] singleSourceShortestPath(int source) {
        dist = new int[graph.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(source);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int i = 0; i < graph.get(u).size(); i++) {
                int v = graph.get(u).get(i);
                int weight = weights.get(u).get(i);

                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    queue.offer(v);
                }
            }
        }

        return dist;
    }

    public int longestPathInDAG() {
        TopologicalSort topoSort = new TopologicalSort(graph);
        List<Integer> topoOrder = topoSort.topologicalSort();
        int[] longestDist = new int[graph.size()];
        Arrays.fill(longestDist, Integer.MIN_VALUE);
        longestDist[topoOrder.get(0)] = 0;

        for (int u : topoOrder) {
            for (int i = 0; i < graph.get(u).size(); i++) {
                int v = graph.get(u).get(i);
                int weight = weights.get(u).get(i);
                if (longestDist[u] + weight > longestDist[v]) {
                    longestDist[v] = longestDist[u] + weight;
                }
            }
        }
        return Arrays.stream(longestDist).max().getAsInt();
    }
}
