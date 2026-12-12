import java.util.*;

class Solution {

    static class Group {
        int start;
        int length;

        Group(int start, int length) {
            this.start = start;
            this.length = length;
        }
    }

    static class SparseTable {
        int[][] st;
        int[] log;
        int n;

        SparseTable(int[] arr) {
            n = arr.length;

            log = new int[n + 1];

            for (int i = 2; i <= n; i++) {
                log[i] = log[i / 2] + 1;
            }

            int levels = log[n] + 1;
            st = new int[levels][n];

            System.arraycopy(arr, 0, st[0], 0, n);

            for (int k = 1; k < levels; k++) {
                for (int i = 0; i + (1 << k) <= n; i++) {
                    st[k][i] = Math.max(
                        st[k - 1][i],
                        st[k - 1][i + (1 << (k - 1))]
                    );
                }
            }
        }

        int query(int left, int right) {
            int k = log[right - left + 1];

            return Math.max(
                st[k][left],
                st[k][right - (1 << k) + 1]
            );
        }
    }

    public List<Integer> maxActiveSectionsAfterTrade(
            String s, int[][] queries) {

        int n = s.length();
        int ones = 0;

        // Count active sections
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }

        // Build zero groups and position mapping
        List<Group> zeroGroups = new ArrayList<>();
        int[] zeroGroupIndex = new int[n];

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '0') {

                if (i > 0 && s.charAt(i - 1) == '0') {
                    zeroGroups.get(zeroGroups.size() - 1).length++;
                } else {
                    zeroGroups.add(new Group(i, 1));
                }
            }

            zeroGroupIndex[i] = zeroGroups.size() - 1;
        }

        List<Integer> answer = new ArrayList<>();

        int count = zeroGroups.size();

        // No valid trade is possible
        if (count < 2) {
            for (int i = 0; i < queries.length; i++) {
                answer.add(ones);
            }
            return answer;
        }

        // Calculate adjacent zero-group sums
        int[] merge = new int[count - 1];

        for (int i = 0; i < count - 1; i++) {
            merge[i] = zeroGroups.get(i).length
                     + zeroGroups.get(i + 1).length;
        }

        SparseTable st = new SparseTable(merge);

        // Process queries
        for (int[] query : queries) {

            int l = query[0];
            int r = query[1];

            int leftIndex = zeroGroupIndex[l];
            int rightIndex = zeroGroupIndex[r];

            int left = leftIndex == -1
                    ? -1
                    : zeroGroups.get(leftIndex).length
                      - (l - zeroGroups.get(leftIndex).start);

            int right = rightIndex == -1
                    ? -1
                    : r - zeroGroups.get(rightIndex).start + 1;

            int start = leftIndex + 1;

            int end = (s.charAt(r) == '1')
                    ? rightIndex
                    : rightIndex - 1;

            int best = ones;

            // Case 1: Both boundaries are zero groups
            if (s.charAt(l) == '0' &&
                s.charAt(r) == '0' &&
                leftIndex + 1 == rightIndex) {

                best = Math.max(best, ones + left + right);

            } else if (start <= end - 1) {

                // Case 2: Fully contained adjacent zero groups
                best = Math.max(
                    best,
                    ones + st.query(start, end - 1)
                );
            }

            // Case 3: Left boundary group with next group
            if (s.charAt(l) == '0' &&
                leftIndex + 1 <= end) {

                best = Math.max(
                    best,
                    ones + left +
                    zeroGroups.get(leftIndex + 1).length
                );
            }

            // Case 4: Right boundary group with previous group
            if (s.charAt(r) == '0' &&
                leftIndex < rightIndex - 1) {

                best = Math.max(
                    best,
                    ones + right +
                    zeroGroups.get(rightIndex - 1).length
                );
            }

            answer.add(best);
        }

        return answer;
    }
}
