class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        int[][] directions = new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(x -> x[2]));
        minHeap.offer(new int[] { 0, 0, grid[0][0] });
        visited[0][0] = true;
        while (!minHeap.isEmpty()) {
            int[] x = minHeap.poll();
            int i = x[0];
            int j = x[1];
            int water = x[2];
            if (i == n - 1 && j == n - 1) {
                return water;
            }
            for (int[] d : directions) {
                int ni = i + d[0];
                int nj = j + d[1];
                if (ni >= 0 && ni < n && nj >= 0 && nj < n && !visited[ni][nj]) {
                    minHeap.offer(new int[] { ni, nj, Math.max(water, grid[ni][nj]) });
                    visited[ni][nj] = true;
                }
            }
        }
        return Integer.MAX_VALUE;
    }
}
