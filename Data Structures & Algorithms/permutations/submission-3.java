class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, new HashSet<>(), new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] nums, Set<Integer> visited, List<Integer> cur, List<List<Integer>> list) {
        if (visited.size() == nums.length) {
            list.add(cur);
            return;
        }

        for (int num : nums) {
            if (!visited.contains(num)) {
                visited.add(num);
                cur.add(num);
                dfs(nums, visited, new ArrayList<>(cur), list);
                visited.remove(num);
                cur.remove(cur.size() - 1);
            }
        }
    }
}