class Solution {
    // public List<Integer> partitionLabels(String s) {
    //     int n = s.length();
    //     int[][] ranges = new int[26][2];
    //     for (int i = 0; i < 26; i++) {
    //         ranges[i][0] = n;
    //         ranges[i][1] = 0;
    //     }
    //     for (int i = 0; i < n; i++) {
    //         int x = s.charAt(i) - 97;
    //         ranges[x][0] = Math.min(ranges[x][0], i);
    //         ranges[x][1] = Math.max(ranges[x][1], i);
    //     }
    //     int left = 0;
    //     int right = 0;
    //     List<Integer> result = new ArrayList<>();
    //     for (int i = 0; i < n; i++) {
    //         int x = s.charAt(i) - 97;
    //         if (ranges[x][0] > right) {
    //             result.add(right - left + 1);
    //             left = ranges[x][0];
    //             right = ranges[x][1];
    //         } else {
    //             left = Math.min(left, ranges[x][0]);
    //             right = Math.max(right, ranges[x][1]);
    //         }
    //     }
    //     if (left <= right) {
    //         result.add(right - left + 1);
    //     }
    //     return result;
    // }

    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        int[] ends = new int[26];
        for (int i = 0; i < n; i++) {
            int x = s.charAt(i) - 97;
            ends[x] = Math.max(ends[x], i);
        }
        int size = 0;
        int end = 0;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = s.charAt(i) - 97;
            end = Math.max(end, ends[x]);
            size++;
            if (i == end) {
                result.add(size);
                size = 0;
            }
        }
        return result;
    }
}
