class Solution {
    public String multiply(String num1, String num2) {
        int[] res = new int[num1.length() + num2.length()];
        int zeroes = 0;

        for (int i = num2.length() - 1; i >= 0; i--) {
            String cur = multiplyByOneDigit(num1, num2.charAt(i));

            int startIdx = res.length - 1 - zeroes;
            for (int j = startIdx; j > startIdx - cur.length(); j--) {
                int num = cur.charAt(cur.length() + j - startIdx - 1) - '0' + res[j];
                
                if (num / 10 > 0) {
                    res[j - 1]++;
                    num %= 10;
                }

                res[j] = num;
            }

            zeroes++;
        }

        int idx = 0;
        while (idx < res.length - 1 && res[idx] == 0) {
            idx++;
        }

        StringBuilder sb = new StringBuilder();
        
        for (int i = idx; i < res.length; i++) {
            sb.append(res[i]);
        }

        return sb.toString();
    }

    private String multiplyByOneDigit(String s, char c) {
        if (s.equals("0") || c == '0') return "0";

        int digit = c - '0';
        StringBuilder res = new StringBuilder();
        int carry = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            int num = (s.charAt(i) - '0') * digit + carry;

            carry = num / 10;
            num %= 10;

            res.append(num);
        }

        if (carry != 0) res.append(carry);

        return res.reverse().toString();
    }
}
