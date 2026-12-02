class Solution {
    public int calculate(String s) {
        s += '+';
        char operator = '+';
        int num = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == ' ') {
                continue;
            } else if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else {
                if (operator == '+') {
                    stack.push(num);
                } else if (operator == '-') {
                    stack.push(-1 * num);
                } else if (operator == '*') {
                    stack.push(stack.pop() * num);
                } else if (operator == '/') {
                    stack.push(stack.pop() / num);
                }

                operator = c;
                num = 0;
            }
        }

        int res = 0;
        for (int i : stack) {
            res += i;
        }

        return res;
    }
}

// 3 + 3 / 2 * 3 =