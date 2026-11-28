class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adjacencies = new HashMap<>();
        for (List<String> x : tickets) {
            adjacencies.computeIfAbsent(x.get(0), k -> new PriorityQueue<>()).offer(x.get(1));
        }
        List<String> result = new ArrayList<>();
        dfs(adjacencies, "JFK", result);
        Collections.reverse(result);
        return result;
    }

    private void dfs(Map<String, PriorityQueue<String>> adjacencies, String source, List<String> result) {
        PriorityQueue<String> destinations = adjacencies.get(source);
        while (destinations != null && !destinations.isEmpty()) {
            String destination = destinations.poll();
            dfs(adjacencies, destination, result);
        }
        result.add(source);
    }
}
