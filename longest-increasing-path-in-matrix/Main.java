class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        Integer[][] memo = new Integer[matrix.length][matrix[0].length];
        int result = -1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result = Math.max(result, dfs(matrix, memo, -1, i, j));
            }
        }
        return result;
    }

    private int dfs(int[][] matrix, Integer[][] memo, int previous, int i, int j) {
        if (i < 0 || j < 0 || i == matrix.length || j == matrix[0].length || matrix[i][j] <= previous) {
            return 0;
        }
        if (memo[i][j] == null) {
            int result = Math.max(dfs(matrix, memo, matrix[i][j], i - 1, j), dfs(matrix, memo, matrix[i][j], i + 1, j));
            result = Math.max(result, dfs(matrix, memo, matrix[i][j], i, j - 1));
            result = Math.max(result, dfs(matrix, memo, matrix[i][j], i, j + 1));
            memo[i][j] = result + 1;
        }
        return memo[i][j];
    }
}
