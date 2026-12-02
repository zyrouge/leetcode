class Solution {
    public int maxCoins(int[] nums) {
        int[] nNums = new int[nums.length + 2];
        nNums[0] = 1;
        nNums[nNums.length - 1] = 1;
        for (int i = 0; i < nums.length; i++) {
            nNums[i + 1] = nums[i];
        }
        Integer[][] memo = new Integer[nNums.length + 1][nNums.length + 1];
        return dfs(nNums, memo, 1, nNums.length - 2);
    }

    private int dfs(int[] nums, Integer[][] memo, int start, int end) {
        if (start > end) {
            return 0;
        }
        if (memo[start][end] == null) {
            memo[start][end] = 0;
            for (int i = start; i <= end; i++) {
                int current = nums[start - 1] * nums[i] * nums[end + 1];
                int result = dfs(nums, memo, start, i - 1) + current + dfs(nums, memo, i + 1, end);
                memo[start][end] = Math.max(memo[start][end], result);
            }
        }
        return memo[start][end];
    }
}
