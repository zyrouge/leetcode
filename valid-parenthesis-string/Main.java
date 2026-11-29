class Solution {
    public boolean checkValidString(String s) {
        Deque<Integer> opened = new ArrayDeque<>();
        Deque<Integer> star = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char x = s.charAt(i);
            if (x == '*') {
                star.push(i);
            } else if (x == '(') {
                opened.push(i);
            } else {
                if (!opened.isEmpty()) {
                    opened.pop();
                } else if (!star.isEmpty()) {
                    star.pop();
                } else {
                    return false;
                }
            }
        }
        while (!opened.isEmpty() && !star.isEmpty() && opened.peek() < star.peek()) {
            opened.pop();
            star.pop();
        }
        return opened.size() == 0;
    }
}
