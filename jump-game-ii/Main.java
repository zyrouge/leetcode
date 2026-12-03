class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = 0;
        int result = 0;
        while (right < n - 1) {
            int maxJump = left;
            for (int i = left; i <= right; i++) {
                if (i + nums[i] >= maxJump + nums[maxJump]) {
                    maxJump = i;
                }
            }
            left = maxJump + 1;
            right = maxJump + nums[maxJump];
            result++;
        }
        return result;
    }

    public int jump(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = 0;
        int result = 0;
        while (right < n - 1) {
            int farthest = 0;
            for (int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            left = right + 1;
            right = farthest;
            result++;
        }
        return result;
    }
}
