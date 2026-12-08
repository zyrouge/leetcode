class Solution {
    // public boolean canPartition(int[] nums) {
    //     int n = nums.length;
    //     int total = 0;
    //     for (int x : nums) {
    //         total += x;
    //     }
    //     if (total % 2 != 0) {
    //         return false;
    //     }
    //     int target = total / 2;
    //     Boolean[][] memo = new Boolean[n + 1][target + 1];
    //     return dfs(nums, memo, 0, target);
    // }

    // public boolean dfs(int[] nums, Boolean[][] memo, int i, int target) {
    //     if (i == nums.length) {
    //         return target == 0;
    //     }
    //     if (target < 0) {
    //         return false;
    //     }
    //     if (memo[i][target] == null) {
    //         memo[i][target] = dfs(nums, memo, i + 1, target) || dfs(nums, memo, i + 1, target - nums[i]);
    //     }
    //     return memo[i][target];
    // }

    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        if (total % 2 != 0) {
            return false;
        }
        int target = total / 2;
        boolean[][] memo = new boolean[n + 1][target + 1];
        for (int i = 0; i <= n; i++) {
            memo[i][0] = true;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {
                memo[i][j] = memo[i - 1][j] || (nums[i - 1] <= j && memo[i - 1][j - nums[i - 1]]);
            }
        }
        return memo[n][target];
    }
}
