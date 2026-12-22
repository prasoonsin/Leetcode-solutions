class Solution {
    public double myPow(double x, int n) {
        if (n == 0) return 1.0;
        if (x == 0.0) return 0.0;
        if (x == 1.0) return 1.0;
        if (x == -1.0) return (n % 2 == 0) ? 1.0 : -1.0;

        double result = Math.exp((double) n * Math.log(Math.abs(x)));

        // For negative base, odd exponent gives a negative result
        if (x < 0 && (n & 1) != 0) {
            result = -result;
        }

        return result;
    }
}