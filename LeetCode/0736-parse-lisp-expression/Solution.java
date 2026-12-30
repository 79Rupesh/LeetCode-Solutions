import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    private String expr;
    private int idx;
    private Map<String, Deque<Integer>> scope;

    public int evaluate(String expression) {
        this.expr = expression;
        this.idx = 0;
        this.scope = new HashMap<>();
        return eval();
    }

    private int eval() {
        // Case 1: Integer (positive or negative)
        if (expr.charAt(idx) != '(') {
            if (Character.isDigit(expr.charAt(idx)) || expr.charAt(idx) == '-') {
                return parseInt();
            }
            // Case 2: Variable lookup from innermost scope
            String var = parseToken();
            return scope.get(var).peek();
        }

        // Case 3: Parenthesized expression '(' ... ')'
        idx++; // skip '('
        char first = expr.charAt(idx);
        int result;

        if (first == 'a') { // "add"
            idx += 4; // skip "add "
            int left = eval();
            idx++;    // skip ' '
            int right = eval();
            result = left + right;
        } else if (first == 'm') { // "mult"
            idx += 5; // skip "mult "
            int left = eval();
            idx++;    // skip ' '
            int right = eval();
            result = left * right;
        } else { // "let"
            idx += 4; // skip "let "
            List<String> assigned = new ArrayList<>();

            while (true) {
                // If next token is '(' or a digit/'-', it must be the final expression
                char ch = expr.charAt(idx);
                if (ch == '(' || ch == '-' || Character.isDigit(ch)) {
                    result = eval();
                    break;
                }

                String var = parseToken();
                // If immediately followed by ')', var itself is the final expression
                if (expr.charAt(idx) == ')') {
                    result = scope.get(var).peek();
                    break;
                }

                idx++; // skip ' '
                int val = eval();
                idx++; // skip ' '

                scope.computeIfAbsent(var, k -> new ArrayDeque<>()).push(val);
                assigned.add(var);
            }

            // Restore outer scope
            for (String var : assigned) {
                scope.get(var).pop();
            }
        }

        idx++; // skip ')'
        return result;
    }

    private String parseToken() {
        int start = idx;
        while (idx < expr.length() && expr.charAt(idx) != ' ' && expr.charAt(idx) != ')') {
            idx++;
        }
        return expr.substring(start, idx);
    }

    private int parseInt() {
        int sign = 1;
        if (expr.charAt(idx) == '-') {
            sign = -1;
            idx++;
        }
        int num = 0;
        while (idx < expr.length() && Character.isDigit(expr.charAt(idx))) {
            num = num * 10 + (expr.charAt(idx) - '0');
            idx++;
        }
        return sign * num;
    }
}
