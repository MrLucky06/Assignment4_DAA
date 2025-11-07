import org.json.*;

import java.io.*;
import java.util.*;

public class GraphParser {
    public static Graph parseGraphFromJSON(String jsonFilePath) throws IOException, JSONException {
        BufferedReader reader = new BufferedReader(new FileReader(jsonFilePath));
        StringBuilder jsonString = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonString.append(line);
        }

        JSONObject json = new JSONObject(jsonString.toString());
        int n = json.getInt("n");
        JSONArray edgesArray = json.getJSONArray("edges");
        List<List<Integer>> graph = new ArrayList<>();
        List<List<Integer>> weights = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            weights.add(new ArrayList<>());
        }

        for (int i = 0; i < edgesArray.length(); i++) {
            JSONObject edge = edgesArray.getJSONObject(i);
            int u = edge.getInt("u");
            int v = edge.getInt("v");
            int w = edge.getInt("w");
            graph.get(u).add(v);
            weights.get(u).add(w);
        }

        return new Graph(graph, weights, json.getInt("source"));
    }
}

class Graph {
    private List<List<Integer>> graph;
    private List<List<Integer>> weights;
    private int source;

    public Graph(List<List<Integer>> graph, List<List<Integer>> weights, int source) {
        this.graph = graph;
        this.weights = weights;
        this.source = source;
    }

    public List<List<Integer>> getGraph() {
        return graph;
    }

    public List<List<Integer>> getWeights() {
        return weights;
    }

    public int getSource() {
        return source;
    }
}
