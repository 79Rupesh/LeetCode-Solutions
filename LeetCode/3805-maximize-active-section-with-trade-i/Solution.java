import java.util.*;

class Solution {
    public int maxActiveSectionsAfterTrade(String s) {

        String t = "1" + s + "1";
        int n = t.length();

        // Store consecutive group lengths and characters
        int[] len = new int[n];
        char[] type = new char[n];

        int groups = 0;

        for (int i = 0; i < n; ) {

            char ch = t.charAt(i);
            int j = i;

            while (j < n && t.charAt(j) == ch) {
                j++;
            }

            type[groups] = ch;
            len[groups] = j - i;
            groups++;

            i = j;
        }

        int active = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                active++;
            }
        }

        int[] prefix = new int[groups];
        int[] suffix = new int[groups];

        // Maximum zero-group length from left
        for (int i = 0; i < groups; i++) {
            prefix[i] = (i == 0) ? 0 : prefix[i - 1];

            if (type[i] == '0') {
                prefix[i] = Math.max(prefix[i], len[i]);
            }
        }

        // Maximum zero-group length from right
        for (int i = groups - 1; i >= 0; i--) {
            suffix[i] = (i == groups - 1) ? 0 : suffix[i + 1];

            if (type[i] == '0') {
                suffix[i] = Math.max(suffix[i], len[i]);
            }
        }

        int bestGain = 0;

        // Select an interior group of ones
        for (int i = 1; i < groups - 1; i++) {

            if (type[i] != '1') {
                continue;
            }

            int leftZero = len[i - 1];
            int rightZero = len[i + 1];

            // Merge the two adjacent zero groups
            int mergedGain = leftZero + rightZero;

            // Find the largest unaffected zero group
            int otherZero = 0;

            if (i >= 3) {
                otherZero = Math.max(otherZero, prefix[i - 2]);
            }

            if (i + 2 < groups) {
                otherZero = Math.max(otherZero, suffix[i + 2]);
            }

            // Choose the best zero group to activate
            int gain = Math.max(
                mergedGain,
                otherZero - len[i]
            );

            bestGain = Math.max(bestGain, gain);
        }

        return active + bestGain;
    }
}
