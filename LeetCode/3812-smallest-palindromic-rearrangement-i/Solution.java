class Solution {
    public String smallestPalindrome(String s) {

        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder left = new StringBuilder();
        char middle = '\0';

        // Build the smallest left half
        for (int i = 0; i < 26; i++) {

            if (freq[i] % 2 == 1) {
                middle = (char) ('a' + i);
            }

            for (int j = 0; j < freq[i] / 2; j++) {
                left.append((char) ('a' + i));
            }
        }

        // Construct the complete palindrome
        String right = left.reverse().toString();
        left.reverse();

        if (middle != '\0') {
            return left.toString() + middle + right;
        }

        return left.toString() + right;
    }
}
