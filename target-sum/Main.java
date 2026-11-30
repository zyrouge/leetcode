class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer>[] dp = new HashMap[n + 1];
        for (int i = 0; i <= n; i++) {
            dp[i] = new HashMap<>();
        }
        dp[0].put(0, 1);
        for (int i = 0; i < n; i++) {
            int current = nums[i];
            for (Map.Entry<Integer, Integer> x : dp[i].entrySet()) {
                int total = x.getKey();
                int possibilities = x.getValue();
                dp[i + 1].put(total + current, dp[i + 1].getOrDefault(total + current, 0) + possibilities);
                dp[i + 1].put(total - current, dp[i + 1].getOrDefault(total - current, 0) + possibilities);
            }
        }
        return dp[n].getOrDefault(target, 0);
    }
}
