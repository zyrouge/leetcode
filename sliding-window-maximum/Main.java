class Solution {
    // public int[] maxSlidingWindow(int[] nums, int k) {
    //     int n = nums.length;
    //     int[] result = new int[n - k + 1];
    //     PriorityQueue<int[]> maxHeap = new PriorityQueue<>(Comparator.<int[]>comparingInt(x -> x[1]).reversed());
    //     for (int i = 0; i < k - 1; i++) {
    //         maxHeap.offer(new int[] { i, nums[i] });
    //     }
    //     for (int i = 0; i < result.length; i++) {
    //         maxHeap.offer(new int[] { i + k - 1, nums[i + k - 1] });
    //         while (maxHeap.peek()[0] < i) {
    //             maxHeap.poll();
    //         }
    //         result[i] = maxHeap.peek()[1];
    //     }
    //     return result;
    // }

    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>();
        int left = 0;
        int right = 0;
        while (right < n) {
            while (!deque.isEmpty() && nums[deque.peekFirst()] < nums[right]) {
                deque.pollFirst();
            }
            deque.offerFirst(right);
            if (deque.peekLast() < left) {
                deque.pollLast();
            }
            if (right >= k - 1) {
                result[left] = nums[deque.peekLast()];
                left++;
            }
            right++;
        }
        return result;
    }
}
