class CountSquares {
    private Map<Integer, Map<Integer, Integer>> pointsMap;

    public CountSquares() {
        pointsMap = new HashMap<>();
    }
    
    public void add(int[] point) {
        pointsMap.computeIfAbsent(point[0], k -> new HashMap<>());
        pointsMap.get(point[0]).put(point[1], pointsMap.get(point[0]).getOrDefault(point[1], 0) + 1);
    }
    
    public int count(int[] point) {
        int x1 = point[0];
        int y1 = point[1];
        if (!pointsMap.containsKey(x1)) {
            return 0;
        }
        int result = 0;
        for (Integer y2 : pointsMap.get(x1).keySet()) {
            int diff = y2 - y1;
            if (diff == 0) {
                continue;
            }
            int x3 = x1 + diff;
            int x4 = x1 - diff;
            result += pointsMap.get(x1).get(y2) *
                   pointsMap.getOrDefault(x3, new HashMap<>()).getOrDefault(y1, 0) *
                   pointsMap.getOrDefault(x3, new HashMap<>()).getOrDefault(y2, 0);
            result += pointsMap.get(x1).get(y2) *
                   pointsMap.getOrDefault(x4, new HashMap<>()).getOrDefault(y1, 0) *
                   pointsMap.getOrDefault(x4, new HashMap<>()).getOrDefault(y2, 0);
        }
        return result;
    }
}
