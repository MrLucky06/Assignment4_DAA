import java.util.*;

public class TopologicalSort {
    private List<List<Integer>> graph;

    public TopologicalSort(List<List<Integer>> graph) {
        this.graph = graph;
    }

    public List<Integer> topologicalSort() {
        int[] inDegree = new int[graph.size()];
        for (List<Integer> edges : graph) {
            for (int v : edges) {
                inDegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < graph.size(); i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> sortedList = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            sortedList.add(u);

            for (int v : graph.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return sortedList;
    }
}
