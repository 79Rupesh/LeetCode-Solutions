import java.util.*;

class Solution {

    public int[] pathExistenceQueries(int n, int[] nums,
                                      int maxDiff, int[][] queries) {

        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) ->
            Integer.compare(nums[a], nums[b]));

        int[] pos = new int[n];
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = nums[order[i]];
            pos[order[i]] = i;
        }

        int[] next = new int[n];
        int right = 0;

        for (int i = 0; i < n; i++) {

            right = Math.max(right, i);

            while (right + 1 < n &&
                   (long) values[right + 1] - values[i] <= maxDiff) {
                right++;
            }

            next[i] = right;
        }

        int LOG = 1;

        while ((1 << LOG) <= n) {
            LOG++;
        }

        int[][] up = new int[LOG][n];

        for (int i = 0; i < n; i++) {
            up[0][i] = next[i];
        }

        for (int k = 1; k < LOG; k++) {
            for (int i = 0; i < n; i++) {
                up[k][i] = up[k - 1][up[k - 1][i]];
            }
        }

        int[] answer = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {

            int u = queries[q][0];
            int v = queries[q][1];

            if (u == v) {
                answer[q] = 0;
                continue;
            }

            int left = pos[u];
            int target = pos[v];

            if (left > target) {
                int temp = left;
                left = target;
                target = temp;
            }

            if (next[left] >= target) {
                answer[q] = 1;
                continue;
            }

            int current = left;
            int jumps = 0;

            for (int k = LOG - 1; k >= 0; k--) {

                if (up[k][current] < target) {
                    current = up[k][current];
                    jumps += (1 << k);
                }
            }

            if (next[current] >= target) {
                answer[q] = jumps + 1;
            } else {
                answer[q] = -1;
            }
        }

        return answer;
    }
}
