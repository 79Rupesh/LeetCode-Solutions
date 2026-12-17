class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;

        int[] dp = new int[4];

        for (int i = n - 1; i >= 0; i--) {
            int sum = 0;
            int best = Integer.MIN_VALUE;

            for (int k = 1; k <= 3 && i + k <= n; k++) {

                sum += stoneValue[i + k - 1];

                best = Math.max(best,
                                sum - dp[(i + k) % 4]);
            }

            dp[i % 4] = best;
        }

        if (dp[0] > 0) return "Alice";
        if (dp[0] < 0) return "Bob";

        return "Tie";
    }
}