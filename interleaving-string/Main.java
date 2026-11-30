class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        return dfs(s1, s2, s3, new Boolean[s1.length() + 1][s2.length() + 1], 0, 0, 0);
    }

    public boolean dfs(String s1, String s2, String s3, Boolean[][] dp, int i, int j, int k) {
        if (k == s3.length()) {
            return (i == s1.length()) && (j == s2.length());
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        boolean result = false;
        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            result = dfs(s1, s2, s3, dp, i + 1, j, k + 1);
        }
        if (!result && j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            result = dfs(s1, s2, s3, dp, i, j + 1, k + 1);
        }
        dp[i][j] = result;
        return result;
    }
}
