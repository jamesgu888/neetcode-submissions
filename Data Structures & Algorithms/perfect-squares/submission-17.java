class Solution {
    List<Integer> list;
    int[][] memo;

    public int numSquares(int n) {
        list = new ArrayList<>();
        int num = 1;

        while (num * num <= n) {
            list.add(0, num * num);
            num++;
        }

        memo = new int[n + 1][num];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return dfs(n, 0);
    }

    private int dfs(int n, int i) {
        if (i >= list.size() || n < 0) {
            return Integer.MAX_VALUE / 2;
        }

        if (memo[n][i] != -1) {
            return memo[n][i];
        }

        if (n == 0) {
            return 0;
        }

        // take square
        int case1 = 1 + dfs(n - list.get(i), i);

        // skip to smaller square
        int case2 = dfs(n, i + 1);

        return memo[n][i] = Math.min(case1, case2);
    }
}