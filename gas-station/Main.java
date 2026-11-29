class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int result = 0;
        int currentLeft = 0;
        int totalLeft = 0;
        for (int i = 0; i < n; i++) {
            int left = gas[i] - cost[i];
            currentLeft += left;
            totalLeft += left;
            if (currentLeft < 0) {
                currentLeft = 0;
                result = i + 1;
            }
        }
        return totalLeft >= 0 ? result : -1;
    }
}
