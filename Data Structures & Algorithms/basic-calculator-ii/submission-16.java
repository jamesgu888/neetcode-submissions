class Solution {
    public int calculate(String s) {
        char operator = '+';
        int num = 0;
        int idx = 0;
        Stack<Integer> stack = new Stack<>();

        while (idx < s.length()) {
            char c = s.charAt(idx);

            if (c == ' ') {
                idx++;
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

            idx++;
        }

        if (operator == '+') {
            stack.push(num);
        } else if (operator == '-') {
            stack.push(-1 * num);
        } else if (operator == '*') {
            stack.push(stack.pop() * num);
        } else if (operator == '/') {
            stack.push(stack.pop() / num);
        }

        int res = 0;
        for (int i : stack) {
            System.out.println(i);
            res += i;
        }

        return res;
    }
}

// 3 + 3 / 2 * 3 =