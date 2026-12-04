class Solution {
    public double myPow(double x, int n) {
        if (x == 0) {
            return 0;
        }
        if (n >= 0) {
            return myPowPositive(x, n);
        }
        return 1 / myPowPositive(x, -n);
    }

    private double myPowPositive(double x, int n) {
        if (n == 0) {
            return 1;
        }
        double result = myPowPositive(x, n / 2);
        return n % 2 == 0 ? result * result : x * result * result;
    }
}
