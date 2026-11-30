class Solution {
    class Pair {
        String string;
        int count;

        Pair(String string, int count) {
            this.string = string;
            this.count = count;
        }
    }

    public String decodeString(String s) {
        Stack<Pair> stack = new Stack<>();
        String cur = "";
        int num = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                stack.push(new Pair(cur, num));
                cur = "";
                num = 0;
            } else if (c == ']') {
                Pair pair = stack.pop();
                String tmp = "";

                for (int j = 0; j < pair.count; j++) {
                    tmp = tmp + cur;
                }

                cur = pair.string + tmp;
            } else {
                cur = cur + c;
            }
        }

        return cur;
    }
}

// a3[b] = a3bbb