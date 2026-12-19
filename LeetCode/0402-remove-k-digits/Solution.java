class Solution {
    public String removeKdigits(String num, int k) {

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            char ch = num.charAt(i);

            while (stack.length() > 0 && k > 0 &&
                   stack.charAt(stack.length() - 1) > ch) {

                stack.deleteCharAt(stack.length() - 1);
                k--;
            }

            stack.append(ch);
        }

        while (k > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }

        int start = 0;

        while (start < stack.length() &&
               stack.charAt(start) == '0') {
            start++;
        }

        return start == stack.length()
                ? "0" : stack.substring(start);
    }
}