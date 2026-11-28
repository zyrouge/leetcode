class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adjacencies = new ArrayList<>();
        int[] totalCost = new int[n];
        for (int i = 0; i < n; i++) {
            adjacencies.add(new ArrayList<>());
            totalCost[i] = Integer.MAX_VALUE;
        }
        totalCost[src] = 0;
        for (int[] x : flights) {
            adjacencies.get(x[0]).add(new int[] { x[1], x[2] });
        }
        int result = Integer.MAX_VALUE;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] { src, 0, 0 });
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            if (current[2] > k) {
                continue;
            }
            for (int[] x : adjacencies.get(current[0])) {
                if (current[1] + x[1] < totalCost[x[0]]) {
                    totalCost[x[0]] = current[1] + x[1];
                    queue.offer(new int[] { x[0], current[1] + x[1], current[2] + 1 });
                }
            }
        }
        return totalCost[dst] != Integer.MAX_VALUE ? totalCost[dst] : -1;
    }
}
