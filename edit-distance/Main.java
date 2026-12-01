class Solution {
    // public int minDistance(String word1, String word2) {
    //     Integer[][] dp = new Integer[word1.length() + 1][word2.length() + 1];
    //     return dfs(word1, word2, dp, 0, 0, word1.length(), word2.length());
    // }

    // private int dfs(String word1, String word2, Integer[][] dp, int i, int j, int max1, int max2) {
    //     if (i == max1) {
    //         return max2 - j;
    //     }
    //     if (j == max2) {
    //         return max1 - i;
    //     }
    //     if (dp[i][j] != null) {
    //         return dp[i][j];
    //     }
    //     if (word1.charAt(i) == word2.charAt(j)) {
    //         dp[i][j] = dfs(word1, word2, dp, i + 1, j + 1, max1, max2);
    //     } else {
    //         int temp = Math.min(dfs(word1, word2, dp, i + 1, j, max1, max2), dfs(word1, word2, dp, i, j + 1, max1, max2));
    //         temp = Math.min(temp, dfs(word1, word2, dp, i + 1, j + 1, max1, max2));
    //         dp[i][j] = temp + 1;
    //     }
    //     return dp[i][j];
    // }

    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length() + 1][word2.length() + 1];
        for (int i = 0; i <= word2.length(); i++) {
            dp[word1.length()][i] = word2.length() - i;
        }
        for (int i = 0; i <= word1.length(); i++) {
            dp[i][word2.length()] = word1.length() - i;
        }
        for (int i = word1.length() - 1; i >= 0; i--) {
            for (int j = word2.length() - 1; j >= 0; j--) {
                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[i][j] = dp[i + 1][j + 1];
                } else {
                    dp[i][j] = 1 + Math.min(Math.min(dp[i + 1][j], dp[i][j + 1]), dp[i + 1][j + 1]);
                }
            }
        }
        return dp[0][0];
    }
}
