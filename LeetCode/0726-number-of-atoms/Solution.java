import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    public String countOfAtoms(String formula) {
        int n = formula.length();
        TreeMap<String, Integer> counts = new TreeMap<>();
        Deque<Integer> multStack = new ArrayDeque<>();
        int multiplier = 1;
        int i = n - 1;

        while (i >= 0) {
            char ch = formula.charAt(i);

            if (Character.isDigit(ch)) {
                int end = i;
                while (i >= 0 && Character.isDigit(formula.charAt(i))) {
                    i--;
                }
                int num = Integer.parseInt(formula.substring(i + 1, end + 1));

                if (i >= 0 && formula.charAt(i) == ')') {
                    multStack.push(multiplier);
                    multiplier *= num;
                    i--; // skip ')'
                } else {
                    // Element followed by a count
                    int atomEnd = i;
                    while (i >= 0 && Character.isLowerCase(formula.charAt(i))) {
                        i--;
                    }
                    String atom = formula.substring(i, atomEnd + 1);
                    counts.put(atom, counts.getOrDefault(atom, 0) + num * multiplier);
                    i--; // move past uppercase letter
                }
            } else if (ch == ')') {
                // ')' with no multiplier means multiplier of 1
                multStack.push(multiplier);
                i--;
            } else if (ch == '(') {
                multiplier = multStack.pop();
                i--;
            } else {
                // Element with implicit count of 1
                int atomEnd = i;
                while (i >= 0 && Character.isLowerCase(formula.charAt(i))) {
                    i--;
                }
                String atom = formula.substring(i, atomEnd + 1);
                counts.put(atom, counts.getOrDefault(atom, 0) + multiplier);
                i--; // move past uppercase letter
            }
        }

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            sb.append(entry.getKey());
            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }

        return sb.toString();
    }
}
