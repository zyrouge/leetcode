class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        int num1n = num1.length();
        int num2n = num2.length();
        int[] answer = new int[num1n + num2n];
        for (int num2i = num2n - 1; num2i >= 0; num2i--) {
            for (int num1i = num1n - 1; num1i >= 0; num1i--) {
                int num1c = num1.charAt(num1i) - '0';
                int num2c = num2.charAt(num2i) - '0';
                int i = num1i + num2i + 1;
                answer[i] += num1c * num2c;
                answer[i - 1] += answer[i] / 10;
                answer[i] %= 10;
            }
        }
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < answer.length && answer[i] == 0) {
            i++;
        }
        while (i < answer.length) {
            result.append(answer[i]);
            i++;
        }
        return result.toString();
    }
}
