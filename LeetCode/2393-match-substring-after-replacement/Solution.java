class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store all allowed character replacements
        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Try every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean matched = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                // Characters must be equal or directly replaceable
                if (original != target && !map[original][target]) {
                    matched = false;
                    break;
                }
            }

            if (matched) {
                return true;
            }
        }

        return false;
    }
}
