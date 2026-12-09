class Solution {
    // public int[] minInterval(int[][] intervals, int[] queries) {
    //     int n = intervals.length;
    //     int qn = queries.length;
    //     Arrays.sort(intervals, Comparator.<int[]>comparingInt(x -> x[0]).thenComparingInt(x -> x[1]));
    //     Integer[] queriesSortedIndices = new Integer[qn];
    //     for (int i = 0; i < qn; i++) {
    //         queriesSortedIndices[i] = i;
    //     }
    //     Arrays.sort(queriesSortedIndices, Comparator.comparingInt(x -> queries[x]));
    //     int[] result = new int[qn];
    //     PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(x -> x[2]));
    //     int i = 0;
    //     for (int qsi = 0; qsi < qn; qsi++) {
    //         int qi = queriesSortedIndices[qsi];
    //         int x = queries[qi];
    //         while (i < n && x >= intervals[i][0]) {
    //             minHeap.offer(new int[] { intervals[i][0], intervals[i][1], intervals[i][1] - intervals[i][0] + 1 });
    //             i++;
    //         }
    //         while (!minHeap.isEmpty() && minHeap.peek()[1] < x) {
    //             minHeap.poll();
    //         }
    //         result[qi] = !minHeap.isEmpty() ? minHeap.peek()[2] : -1;
    //     }
    //     return result;
    // }

    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int qn = queries.length;
        Arrays.sort(intervals, Comparator.<int[]>comparingInt(x -> x[0]).thenComparingInt(x -> x[1]));
        PriorityQueue<int[]> queriesMinHeap = new PriorityQueue<>(Comparator.comparingInt(x -> x[1]));
        for (int i = 0; i < qn; i++) {
            queriesMinHeap.offer(new int[] { i, queries[i] });
        }
        int[] result = new int[qn];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(x -> x[2]));
        int i = 0;
        while (!queriesMinHeap.isEmpty()) {
            int[] x = queriesMinHeap.poll();
            while (i < n && x[1] >= intervals[i][0]) {
                minHeap.offer(new int[] { intervals[i][0], intervals[i][1], intervals[i][1] - intervals[i][0] + 1 });
                i++;
            }
            while (!minHeap.isEmpty() && minHeap.peek()[1] < x[1]) {
                minHeap.poll();
            }
            result[x[0]] = !minHeap.isEmpty() ? minHeap.peek()[2] : -1;
        }
        return result;
    }
}
