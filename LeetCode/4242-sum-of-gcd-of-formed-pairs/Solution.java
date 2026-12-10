import java.util.*;

class Solution {
    public long gcdSum(int[] nums) {

        int n = nums.length;
        int[] prefixGcd = new int[n];

        int maxValue = 0;

        // Build prefixGcd array
        for (int i = 0; i < n; i++) {

            maxValue = Math.max(maxValue, nums[i]);

            prefixGcd[i] = gcd(nums[i], maxValue);
        }

        // Sort the prefixGcd array
        Arrays.sort(prefixGcd);

        long sum = 0;

        // Pair smallest with largest
        int left = 0;
        int right = n - 1;

        while (left < right) {

            sum += gcd(prefixGcd[left], prefixGcd[right]);

            left++;
            right--;
        }

        return sum;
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
