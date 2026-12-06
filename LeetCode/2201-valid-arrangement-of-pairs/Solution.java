import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Create graph and degree maps
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Step 2: Build directed graph
        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayDeque<>())
                 .addLast(end);

            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        // Step 3: Find starting node
        int startNode = pairs[0][0];

        for (int node : outDegree.keySet()) {

            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        // Step 4: Hierholzer's Algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                int next = graph.get(node).removeLast();
                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Step 5: Reverse the path
        Collections.reverse(path);

        // Step 6: Convert path into pairs
        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            answer[i][0] = path.get(i);
            answer[i][1] = path.get(i + 1);
        }

        return answer;
    }
}
