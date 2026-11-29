class Solution {
    public int reverse(int x) {
        int remaining = x > -1 ? x : -x;
        int result = 0;
        int maxLimit = Integer.MAX_VALUE / 10;
        while (remaining > 0) {
            if (result > maxLimit) {
                return 0;
            }
            result *= 10;
            result += remaining % 10;
            remaining /= 10;
        }
        return x > -1 ? result : -result;
    }
}
