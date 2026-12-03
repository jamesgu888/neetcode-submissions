class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> set = new HashSet<>();
        int res = 0;

        for (String email : emails) {
            String simple = simplify(email);
            if (!set.contains(simple)) {
                res++;
                set.add(simple);
            }
        }

        return res;
    }

    private String simplify(String email) {
        StringBuilder sb = new StringBuilder();
        String[] names = email.split("@");

        for (char c : names[0].toCharArray()) {
            if (c == '+') break;
            if (c == '.') continue;

            sb.append(c);
        }

        sb.append(names[1]);
        return sb.toString();
    }
}