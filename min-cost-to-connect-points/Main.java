class Solution {
    private static class DSU {
        private int length;
        private int[] parent;
        private int[] rank;

        public DSU(int length) {
            this.length = length;
            parent = new int[length + 1];
            rank = new int[length + 1];
            for (int i = 0; i <= length; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        public boolean union(int nodeA, int nodeB) {
            int parentA = find(nodeA);
            int parentB = find(nodeB);
            if (parentA == parentB) {
                return false;
            }
            if (rank[parentA] > rank[parentB]) {
                parent[parentB] = parentA;
            } else if (rank[parentB] > rank[parentA]) {
                parent[parentA] = parentB;
            } else {
                parent[parentA] = parentB;
                rank[parentB]++;
            }
            return true;
        }
    }
    
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> edges = new PriorityQueue<>(Comparator.comparingInt(x -> x[2]));
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points.length; j++) {
                edges.offer(new int[] { i, j, calculateDistance(points[i], points[j]) });
            }
        }
        DSU dsu = new DSU(points.length);
        int result = 0;
        while (!edges.isEmpty()) {
            int[] x = edges.poll();
            if (dsu.union(x[0], x[1])) {
                result += x[2];
            }
        }
        return result;
    }

    private int calculateDistance(int[] a, int[] b) {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }
}
