class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int buckets = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Already fed by the bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing a bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }

                // Otherwise, place a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }

                // No available position
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
