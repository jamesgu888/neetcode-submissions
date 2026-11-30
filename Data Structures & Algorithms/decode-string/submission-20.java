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
        StringBuilder sb = new StringBuilder();
        int num = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                stack.push(new Pair(sb.toString(), num));
                sb = new StringBuilder();
                num = 0;
            } else if (c == ']') {
                Pair pair = stack.pop();
                StringBuilder tmp = new StringBuilder();

                for (int j = 0; j < pair.count; j++) {
                    tmp.append(sb);
                }

                sb = new StringBuilder(pair.string);
                sb.append(tmp.toString());
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}

// a3[b] = a3bbb