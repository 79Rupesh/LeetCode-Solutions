import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        
        // Stores the last seen index for each lowercase letter 'a' - 'z'
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            int prev = lastSeen[ch];
            
            // Number of substrings where s[i] is the first occurrence of this character
            totalAppeal += (long) (i - prev) * (n - i);
            
            lastSeen[ch] = i;
        }
        
        return totalAppeal;
    }
}
