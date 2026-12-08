class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] memo = new Boolean[s.length() + 1][p.length()];
        return dfs(s, p, memo, 0, 0);
    }

    public boolean dfs(String s, String p, Boolean[][] memo, int si, int pi) {
        if (pi == p.length()) {
            return si == s.length();
        }
        if (memo[si][pi] == null) {
            boolean matches = si < s.length() && (s.charAt(si) == p.charAt(pi) || p.charAt(pi) == '.');
            if (pi + 1 < p.length() && p.charAt(pi + 1) == '*') {
                memo[si][pi] = (matches && dfs(s, p, memo, si + 1, pi)) || dfs(s, p, memo, si, pi + 2);
            } else {
                memo[si][pi] = matches && dfs(s, p, memo, si + 1, pi + 1);
            }
        }
        return memo[si][pi];
    }

    // public boolean isMatch(String s, String p) {
    //     int sn = s.length();
    //     int pn = p.length();
    //     boolean[][] dp = new boolean[sn + 1][pn + 1];
    //     dp[sn][pn] = true;
    //     for (int si = sn; si >= 0; si--) {
    //         for (int pi = pn - 1; pi >= 0; pi--) {
    //             boolean match = si < sn && (p.charAt(pi) == '.' || s.charAt(si) == p.charAt(pi));
    //             if (pi + 1 < pn && p.charAt(pi + 1) == '*') {
    //                 dp[si][pi] = dp[si][pi + 2];
    //                 if (match) {
    //                     dp[si][pi] = dp[si + 1][pi] || dp[si][pi];
    //                 }
    //             } else if (match) {
    //                 dp[si][pi] = dp[si + 1][pi + 1];
    //             }
    //         }
    //     }
    //     return dp[0][0];
    // }
}
