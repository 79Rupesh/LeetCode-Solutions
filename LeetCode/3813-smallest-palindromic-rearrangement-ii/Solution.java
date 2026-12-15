class Solution {

    public String smallestPalindrome(String s, int k) {

        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Build frequency of the first half
        int[] half = new int[26];
        char middle = '\0';

        for (int i = 0; i < 26; i++) {
            half[i] = freq[i] / 2;

            if (freq[i] % 2 == 1) {
                middle = (char) ('a' + i);
            }
        }

        int total = 0;

        for (int count : half) {
            total += count;
        }

        // Check whether at least k arrangements exist
        if (countWays(half, total, k) < k) {
            return "";
        }

        StringBuilder left = new StringBuilder();

        // Construct the k-th lexicographically smallest half
        for (int pos = 0; pos < total; pos++) {

            for (int i = 0; i < 26; i++) {

                if (half[i] == 0) {
                    continue;
                }

                // Temporarily select this character
                half[i]--;

                int remaining = total - pos - 1;

                long ways = countWays(half, remaining, k);

                if (ways >= k) {

                    left.append((char) ('a' + i));
                    break;

                } else {

                    // Skip all permutations starting with this character
                    k -= (int) ways;
                    half[i]++;
                }
            }
        }

        String firstHalf = left.toString();
        String secondHalf = left.reverse().toString();

        if (middle != '\0') {
            return firstHalf + middle + secondHalf;
        }

        return firstHalf + secondHalf;
    }

    // Count distinct permutations, capped at k
    private long countWays(int[] freq, int total, int limit) {

        long ways = 1;
        int used = 0;

        for (int count : freq) {

            if (count == 0) {
                continue;
            }

            long combinations = combination(
                used + count, count, limit
            );

            ways = ways * combinations;

            if (ways >= limit) {
                return limit;
            }

            used += count;
        }

        return ways;
    }

    // Calculate nCr, stopping once the result reaches limit
    private long combination(int n, int r, int limit) {

        r = Math.min(r, n - r);

        long result = 1;

        for (int i = 1; i <= r; i++) {

            result = result * (n - r + i) / i;

            if (result >= limit) {
                return limit;
            }
        }

        return result;
    }
}
