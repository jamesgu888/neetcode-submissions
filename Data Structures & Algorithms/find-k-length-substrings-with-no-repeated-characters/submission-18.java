class Solution {
    public int numKLenSubstrNoRepeats(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int l = 0;
        int res = 0;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            int length = r - l + 1;
            map.putIfAbsent(c, 0);
            map.put(c, map.get(c) + 1);

            if (length > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                if (map.get(s.charAt(l)) == 0)
                    map.remove(s.charAt(l));

                l++;
                length--;
            }

            if (length == k) {
                if (map.size() == length) {
                    res++;
                }
            }
        }

        return res;
    }
}
