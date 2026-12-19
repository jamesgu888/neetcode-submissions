class Solution {
    public String reverseParentheses(String s) {
        Stack<String> stack = new Stack<>();
        StringBuilder cur = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                stack.push(cur.toString());
                cur = new StringBuilder();
            } else if (c == ')') {
                cur.reverse();
                cur.insert(0, stack.pop());
            } else {
                cur.append(c);
            }
        }

        return cur.toString();
    }
}


// (a(bc)) = (acb) = bca

// (a((bc))) = (acb) = cba