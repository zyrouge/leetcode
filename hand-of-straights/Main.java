class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < hand.length; i++) {
            if (!counts.containsKey(hand[i])) {
                minHeap.offer(hand[i]);
                counts.put(hand[i], 1);
            } else {
                counts.put(hand[i], counts.getOrDefault(hand[i], 0) + 1);
            }
        }
        while (!minHeap.isEmpty()) {
            int current = minHeap.peek();
            for (int i = 0; i < groupSize; i++) {
                int available = counts.getOrDefault(current, 0);
                if (available == 0) {
                    return false;
                }
                if (available == 1 && current == minHeap.peek()) {
                    minHeap.poll();
                }
                counts.put(current, available - 1);
                current++;
            }
        }
        return true;
    }
}
