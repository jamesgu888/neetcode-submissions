class Solution {
    public String simplifyPath(String path) {
        StringBuilder cur = new StringBuilder("");
        Stack<StringBuilder> stack = new Stack<>();

        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);

            if (c == '/') {
                if (cur.toString().equals("..")) {
                    if (!stack.isEmpty())
                        stack.pop();
                } else if (cur.length() > 0 && !cur.toString().equals(".")) {
                    stack.push(cur);
                }

                cur = new StringBuilder();
            } else {
                cur.append(c);
            }
        }

        if (cur.length() != 0) {
            if (cur.toString().equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else if (cur.length() > 0 && !cur.toString().equals(".")) {
                stack.push(cur);
            }
        }

        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder res = new StringBuilder();

        for (StringBuilder sb : stack) {
            res.append("/" + sb.toString());
        }

        return res.toString();
    }
}