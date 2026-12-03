class Solution {
    public String reorganizeString(String s) {
        Map<Character, Integer> map = new HashMap<>();
        Set<String> memo = new HashSet<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        return dfs(s, map, "", memo);
    }

    private String dfs(String s, Map<Character, Integer> map, String cur, Set<String> memo) {
        String hash = "";
        
        if (cur.length() > 0) hash = cur.charAt(cur.length() - 1) + map.values().toString();
        if (memo.contains(hash)) {
            return "";
        }

        if (cur.length() == s.length()) {
            return cur;
        }

        for (char c : map.keySet()) {
            if (map.get(c) == 0) continue;

            if (!cur.isEmpty() && cur.charAt(cur.length() - 1) == c) continue;

            map.put(c, map.get(c) - 1);
            String test = dfs(s, map, cur + c, memo);
            if (!test.equals("")) return test;
            map.put(c, map.get(c) + 1);
        }

        memo.add(hash);
        return "";
    }
}