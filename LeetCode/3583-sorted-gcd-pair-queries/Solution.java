class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] freq = new int[max + 1];

        for (int num : nums) {
            freq[num]++;
        }

        // Count numbers divisible by each value
        long[] divisible = new long[max + 1];

        for (int d = 1; d <= max; d++) {
            for (int j = d; j <= max; j += d) {
                divisible[d] += freq[j];
            }
        }

        // Count pairs having exactly GCD = d
        long[] gcdPairs = new long[max + 1];

        for (int d = max; d >= 1; d--) {

            long count = divisible[d];

            gcdPairs[d] = count * (count - 1) / 2;

            for (int j = d + d; j <= max; j += d) {
                gcdPairs[d] -= gcdPairs[j];
            }
        }

        // Prefix sum of GCD pair counts
        for (int d = 1; d <= max; d++) {
            gcdPairs[d] += gcdPairs[d - 1];
        }

        // Answer each query using binary search
        int[] answer = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            long target = queries[i];
            int left = 1;
            int right = max;

            while (left < right) {

                int mid = left + (right - left) / 2;

                if (gcdPairs[mid] > target) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            answer[i] = left;
        }

        return answer;
    }
}
