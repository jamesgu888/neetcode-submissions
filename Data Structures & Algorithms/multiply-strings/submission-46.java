class Solution {
    public String multiply(String num1, String num2) {
        String res = "";
        int zeroes = 0;

        for (int i = num2.length() - 1; i >= 0; i--) {
            StringBuilder cur = new StringBuilder(multiplyByOneDigit(num1, num2.charAt(i)));

            for (int j = 0; j < zeroes; j++) {
                cur.append("0");
            }

            zeroes++;
            res = add(res, cur.toString());
        }

        return res;
    }

    private String add(String num1, String num2) {
        StringBuilder res = new StringBuilder();
        int ptr1 = num1.length() - 1;
        int ptr2 = num2.length() - 1;
        int carry = 0;

        while (ptr1 >= 0 || ptr2 >= 0) {
            int num = carry;

            if (ptr1 >= 0) {
                num += num1.charAt(ptr1) - '0';
                ptr1--;
            }
            
            if (ptr2 >= 0) {
                num += num2.charAt(ptr2) - '0';
                ptr2--;
            }

            carry = num / 10;
            num %= 10;

            res.append(num);
        }

        if (carry != 0) res.append(carry);

        return res.reverse().toString();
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
