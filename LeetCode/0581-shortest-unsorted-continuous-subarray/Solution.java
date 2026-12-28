class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int left = -1;
        int right = -1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (nums[i] < max) {
                right = i;
            } else {
                max = nums[i];
            }
            int j = n - 1 - i;
            if (nums[j] > min) {
                left = j;
            } else {
                min = nums[j];
            }
        }
        return right == -1 ? 0 : right - left + 1;
    }
}
