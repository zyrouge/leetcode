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
            if (node != parent[node]) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        public boolean union(int x, int y) {
            int px = find(x);
            int py = find(y);
            if (px == py) {
                return false;
            }
            if (rank[px] > rank[py]) {
                parent[py] = px;
            } else if (rank[px] < rank[py]) {
                parent[px] = py;
            } else {
                parent[px] = py;
                rank[py]++;
            }
            return true;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu = new DSU(edges.length);
        for (int[] x : edges) {
            if (!dsu.union(x[0], x[1])) {
                return x;
            }
        }
        return null;
    }
}
