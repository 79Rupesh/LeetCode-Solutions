class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {

        int m = nums1.length;
        int n = nums2.length;

        int[] ans = new int[k];

        for (int i = Math.max(0, k - n);
             i <= Math.min(k, m); i++) {

            int[] a = maxSubsequence(nums1, i);
            int[] b = maxSubsequence(nums2, k - i);

            int[] candidate = merge(a, b);

            if (greater(candidate, 0, ans, 0)) {
                ans = candidate;
            }
        }

        return ans;
    }

    private int[] maxSubsequence(int[] nums, int k) {

        int[] stack = new int[k];
        int size = 0;
        int drop = nums.length - k;

        for (int num : nums) {

            while (size > 0 && drop > 0 &&
                   stack[size - 1] < num) {
                size--;
                drop--;
            }

            if (size < k) {
                stack[size++] = num;
            } else {
                drop--;
            }
        }

        return stack;
    }

    private int[] merge(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];

        int i = 0;
        int j = 0;

        for (int p = 0; p < result.length; p++) {

            if (greater(a, i, b, j)) {
                result[p] = a[i++];
            } else {
                result[p] = b[j++];
            }
        }

        return result;
    }

    private boolean greater(int[] a, int i,
                            int[] b, int j) {

        while (i < a.length && j < b.length &&
               a[i] == b[j]) {
            i++;
            j++;
        }

        return j == b.length ||
               (i < a.length && a[i] > b[j]);
    }
}