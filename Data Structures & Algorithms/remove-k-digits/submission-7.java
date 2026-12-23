class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            int cur = num.charAt(i) - '0';

            while (!stack.isEmpty() && k > 0 && stack.peek() > cur) {
                stack.pop();
                k--;
            }

            stack.push(cur);
        }

        while (k > 0) {
            stack.pop();
            k--;
        }

        StringBuilder res = new StringBuilder();
        for (int i : stack) {
            res.append(i);
        }

        int i = 0;
        while (i < res.length() && res.charAt(i) == '0') {
            i++;
        }

        return (res.substring(i).equals("")) ? "0" : res.substring(i);
    }
}
