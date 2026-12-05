class Solution {
    public String resultingString(String s) {

        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            // Check whether current and stack top are consecutive
            if (top >= 0 &&
                (Math.abs(stack[top] - current) == 1 ||
                 Math.abs(stack[top] - current) == 25)) {

                // Remove the previous character
                top--;

            } else {

                // Push current character
                stack[++top] = current;
            }
        }

        // Build the resulting string
        return new String(stack, 0, top + 1);
    }
}
