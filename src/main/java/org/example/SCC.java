import java.util.*;

public class SCC {
    private List<List<Integer>> graph;
    private int[] low, disc, parent;
    private boolean[] inStack;
    private Stack<Integer> stack;
    private List<List<Integer>> components;
    private int time = 0;

    public SCC(List<List<Integer>> graph) {
        this.graph = graph;
        low = new int[graph.size()];
        disc = new int[graph.size()];
        parent = new int[graph.size()];
        inStack = new boolean[graph.size()];
        stack = new Stack<>();
        components = new ArrayList<>();
        Arrays.fill(parent, -1);
        Arrays.fill(disc, -1);
    }

    public List<List<Integer>> findSCC() {
        for (int i = 0; i < graph.size(); i++) {
            if (disc[i] == -1) {
                dfs(i);
            }
        }
        return components;
    }

    private void dfs(int u) {
        disc[u] = low[u] = ++time;
        stack.push(u);
        inStack[u] = true;

        for (int v : graph.get(u)) {
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (inStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            List<Integer> component = new ArrayList<>();
            while (stack.peek() != u) {
                component.add(stack.pop());
                inStack[stack.peek()] = false;
            }
            component.add(stack.pop());
            inStack[u] = false;
            components.add(component);
        }
    }
}
