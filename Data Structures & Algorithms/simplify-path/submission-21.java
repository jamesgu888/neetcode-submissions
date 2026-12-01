class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();

        for (String string : path.split("/")) {
            if (string.length() == 0) continue;

            if (string.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else if (!string.equals(".")) {
                stack.push(string);
            }
        }

        StringBuilder res = new StringBuilder();

        for (String string : stack) {
            res.append("/" + string);
        }

        return (res.isEmpty()) ? "/" : res.toString();
    }
}