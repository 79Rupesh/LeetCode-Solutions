class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int MAX = 200;

    public int subsequencePairCount(int[] nums) {

        long[][] dp = new long[MAX + 1][MAX + 1];

        // Initially, both subsequences are empty
        dp[0][0] = 1;

        for (int num : nums) {

            long[][] next = new long[MAX + 1][MAX + 1];

            for (int g1 = 0; g1 <= MAX; g1++) {
                for (int g2 = 0; g2 <= MAX; g2++) {

                    if (dp[g1][g2] == 0) {
                        continue;
                    }

                    long ways = dp[g1][g2];

                    // Option 1: Do not select the current element
                    next[g1][g2] =
                        (next[g1][g2] + ways) % MOD;

                    // Option 2: Add element to subsequence 1
                    int newGcd1 = gcd(g1, num);

                    next[newGcd1][g2] =
                        (next[newGcd1][g2] + ways) % MOD;

                    // Option 3: Add element to subsequence 2
                    int newGcd2 = gcd(g2, num);

                    next[g1][newGcd2] =
                        (next[g1][newGcd2] + ways) % MOD;
                }
            }

            dp = next;
        }

        long answer = 0;

        // Both subsequences must be non-empty
        for (int g = 1; g <= MAX; g++) {
            answer = (answer + dp[g][g]) % MOD;
        }

        return (int) answer;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
