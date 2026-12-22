class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return 0;
        }
        
        // suffixMin[i] stores the minimum value in arr[i ... n-1]
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(arr[i], suffixMin[i + 1]);
        }
        
        int chunks = 1; // Kam se kam 1 chunk hamesha possible hai
        int prefixMax = arr[0];
        
        for (int i = 0; i < n - 1; i++) {
            prefixMax = Math.max(prefixMax, arr[i]);
            // Valid cut between index i and i + 1
            if (prefixMax <= suffixMin[i + 1]) {
                chunks++;
            }
        }
        
        return chunks;
    }
}
