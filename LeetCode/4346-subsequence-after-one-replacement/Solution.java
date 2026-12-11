
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        // Earliest positions for matching prefixes
        left[0] = 0;

        for (int i = 0; i < m; i++) {
            int j = left[i];

            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            left[i + 1] = (j == n) ? n + 1 : j + 1;
        }

        // Already a subsequence without replacement
        if (left[m] <= n) {
            return true;
        }

        // Latest positions for matching suffixes
        right[m] = n;

        for (int i = m - 1; i >= 0; i--) {
            int j = right[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = j;
        }

        // Try replacing each character once
        for (int i = 0; i < m; i++) {

            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
