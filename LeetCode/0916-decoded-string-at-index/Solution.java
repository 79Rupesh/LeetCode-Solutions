class Solution {
    public String decodeAtIndex(String s, int k) {
        long size = 0;
        int n = s.length();

        // Step 1: Compute the total length of the decoded string
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                size *= (ch - '0');
            } else {
                size++;
            }
        }

        // Step 2: Walk backwards and shrink size/k using modulo
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            k %= size;

            if (k == 0 && Character.isLetter(ch)) {
                return String.valueOf(ch);
            }

            if (Character.isDigit(ch)) {
                size /= (ch - '0');
            } else {
                size--;
            }
        }

        return "";
    }
}
