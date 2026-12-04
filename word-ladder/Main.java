class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);    
        Queue<String> queue = new LinkedList<>();
        int result = 0;
        queue.offer(beginWord);
        while (!queue.isEmpty()) {
            result++;
            for (int i = queue.size(); i > 0; i--) {
                String x = queue.poll();
                if (x.equals(endWord)) {
                    return result;
                }
                char[] chars = x.toCharArray();
                for (int j = 0; j < x.length(); j++) {
                    char original = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) {
                            continue;
                        }
                        chars[j] = c;
                        String y = new String(chars);
                        if (words.remove(y)) {
                            queue.offer(y);
                        }
                    }
                    chars[j] = original;
                }
            }
        }
        return 0;
    }
}
