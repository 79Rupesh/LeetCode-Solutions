import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean isValid(String code) {
        Deque<String> stack = new ArrayDeque<>();
        int n = code.length();
        int i = 0;

        while (i < n) {
            // Everything must be wrapped inside an outer tag
            if (i > 0 && stack.isEmpty()) {
                return false;
            }

            if (code.startsWith("<![CDATA[", i)) {
                int j = i + 9;
                i = code.indexOf("]]>", j);
                if (i < 0) {
                    return false;
                }
                i += 3;
            } else if (code.startsWith("</", i)) {
                int j = i + 2;
                i = code.indexOf('>', j);
                if (i < 0 || i == j || i - j > 9) {
                    return false;
                }
                String tagName = code.substring(j, i);
                if (stack.isEmpty() || !stack.pop().equals(tagName)) {
                    return false;
                }
                i++;
            } else if (code.startsWith("<", i)) {
                int j = i + 1;
                i = code.indexOf('>', j);
                if (i < 0 || i == j || i - j > 9) {
                    return false;
                }
                for (int k = j; k < i; k++) {
                    char ch = code.charAt(k);
                    if (ch < 'A' || ch > 'Z') {
                        return false;
                    }
                }
                stack.push(code.substring(j, i));
                i++;
            } else {
                i++;
            }
        }

        return stack.isEmpty();
    }
}
