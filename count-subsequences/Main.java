class Solution {
    // public int numDistinct(String s, String t) {
    //     Integer[][] memo = new Integer[s.length()][t.length()];
    //     return dfs(s, t, memo, 0, 0);
    // }
    
    // private int dfs(String s, String t, Integer[][] memo, int si, int ti) {
    //     if (ti == t.length()) {
    //         return 1;
    //     }
    //     if (si == s.length()) {
    //         return 0;
    //     }
    //     if (memo[si][ti] == null) {
    //         int result = 0;
    //         if (s.charAt(si) == t.charAt(ti)) {
    //             result += dfs(s, t, memo, si + 1, ti + 1);
    //         }
    //         result += dfs(s, t, memo, si + 1, ti);
    //         memo[si][ti] = result;
    //     }
    //     return memo[si][ti];
    // }

    public int numDistinct(String s, String t) {
        int sc = s.length();
        int tc = t.length();
        int[][] dp = new int[sc + 1][tc + 1];
        for (int i = 0; i <= sc; i++) {
            dp[i][tc] = 1;
        }
        for (int i = sc - 1; i >= 0; i--) {
            for (int j = tc - 1; j >= 0; j--) {
                dp[i][j] = dp[i + 1][j];
                if (s.charAt(i) == t.charAt(j)) {
                    dp[i][j] += dp[i + 1][j + 1];
                }
            }
        }
        return dp[0][0];
    }
}
