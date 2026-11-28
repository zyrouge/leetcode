class Solution {
    // public int networkDelayTime(int[][] times, int n, int k) {
    //     boolean[] visited = new boolean[n + 1];
    //     Map<Integer, List<int[]>> edges = new HashMap<>();
    //     for (int[] x : times) {
    //         List<int[]> adjacents = edges.get(x[0]);
    //         if (adjacents == null) {
    //             adjacents = new ArrayList<>();
    //             edges.put(x[0], adjacents);
    //         }
    //         adjacents.add(new int[] { x[1], x[2] });
    //     }
    //     Map<Integer, Integer> timesTaken = new HashMap<>();
    //     for (int node = 1; node <= n; node++) {
    //         timesTaken.put(node, Integer.MAX_VALUE);
    //     }
    //     dfs(edges, timesTaken, k, 0);
    //     int result = Collections.max(timesTaken.values());
    //     if (result == Integer.MAX_VALUE) {
    //         return -1;
    //     }
    //     return result;
    // }

    // private void dfs(Map<Integer, List<int[]>> edges, Map<Integer, Integer> timesTaken, int node, int timeTaken) {
    //     if (timesTaken.get(node) <= timeTaken) {
    //         return;
    //     }
    //     timesTaken.put(node, timeTaken);
    //     for (int[] x : edges.getOrDefault(node, Collections.emptyList())) {
    //         dfs(edges, timesTaken, x[0], timeTaken + x[1]);
    //     }
    // }

    // public int networkDelayTime(int[][] times, int n, int k) {
    //     int[] distances = new int[n + 1];
    //     Arrays.fill(distances, Integer.MAX_VALUE);
    //     distances[0] = 0;
    //     distances[k] = 0;
    //     for (int i = 0; i < n - 1; i++) {
    //         for (int[] x : times) {
    //             if (distances[x[0]] != Integer.MAX_VALUE && distances[x[0]] + x[2] < distances[x[1]]) {
    //                 distances[x[1]] = distances[x[0]] + x[2];
    //             }
    //         }
    //     }
    //     int result = Arrays.stream(distances).max().getAsInt();
    //     return result != Integer.MAX_VALUE ? result : -1;
    // }

    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adjacents = new HashMap<>();
        for (int[] x : times) {
            adjacents
                .computeIfAbsent(x[0], key -> new ArrayList<>())
                .add(new int[] { x[1], x[2] });
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(x -> x[1]));
        Set<Integer> visited = new HashSet<>();
        minHeap.offer(new int[] { k, 0 });
        int timeTaken = 0;
        while (!minHeap.isEmpty()) {
            int[] x = minHeap.poll();
            if (visited.contains(x[0])) {
                continue;
            }
            visited.add(x[0]);
            timeTaken = x[1];
            for (int[] p : adjacents.getOrDefault(x[0], Collections.emptyList())) {
                if (!visited.contains(p[0])) {
                    minHeap.offer(new int[] { p[0], x[1] + p[1] });
                }
            }
        }
        return visited.size() == n ? timeTaken : -1;
    }
}
