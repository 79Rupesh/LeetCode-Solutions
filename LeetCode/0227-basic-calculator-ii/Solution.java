class Solution {
    public int calculate(String s) {
        int n = s.length();
        int result = 0;
        int lastNumber = 0;
        int num = 0;
        char sign = '+';
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }
            if ((!Character.isDigit(ch) && ch != ' ') || i == n - 1) {
                if (sign == '+') {
                    result += lastNumber;
                    lastNumber = num;
                } else if (sign == '-') {
                    result += lastNumber;
                    lastNumber = -num;
                } else if (sign == '*') {
                    lastNumber = lastNumber * num;
                } else if (sign == '/') {
                    lastNumber = lastNumber / num; // Truncates toward zero
                }
                
                sign = ch;
                num = 0;
            }
        }
        
        return result + lastNumber;
    }
}
