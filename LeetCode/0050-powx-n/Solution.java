class Solution {
    public double myPow(double x, int n) {

        long power = Math.abs((long) n);

        double result = 1.0;
        double base = x;

        while (power > 0) {

            if (power % 2 == 1) {
                result = result * base;
            }

            base = base * base;
            power = power / 2;
        }

        if (n < 0) {
            return 1.0 / result;
        }

        return result;
    }
}
