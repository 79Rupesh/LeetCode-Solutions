class Solution {
    public int uniqueXorTriplets(int[] nums) {

        boolean[] pairXor = new boolean[2048];
        boolean[] tripletXor = new boolean[2048];

        // Step 1: Generate all possible XOR pairs
        for (int a : nums) {
            for (int b : nums) {
                pairXor[a ^ b] = true;
            }
        }

        // Step 2: Generate all possible XOR triplets
        for (int i = 0; i < 2048; i++) {

            if (pairXor[i]) {

                for (int num : nums) {
                    tripletXor[i ^ num] = true;
                }
            }
        }

        // Step 3: Count unique XOR values
        int count = 0;

        for (boolean present : tripletXor) {
            if (present) {
                count++;
            }
        }

        return count;
    }
}
