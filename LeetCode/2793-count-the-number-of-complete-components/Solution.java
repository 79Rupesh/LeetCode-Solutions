import java.util.*;

class Solution {
    public int countCompleteComponents(int n, int[][] edges) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                int[] result = new int[2];

                dfs(i, graph, visited, result);

                int vertices = result[0];
                int degreeSum = result[1];

                int actualEdges = degreeSum / 2;
                int requiredEdges = vertices * (vertices - 1) / 2;

                if (actualEdges == requiredEdges) {
                    count++;
                }
            }
        }

        return count;
    }

    private void dfs(int node, List<List<Integer>> graph,
                     boolean[] visited, int[] result) {

        visited[node] = true;

        result[0]++;
        result[1] += graph.get(node).size();

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, result);
            }
        }
    }
}
