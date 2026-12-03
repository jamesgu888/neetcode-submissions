class Solution {
    int[] memo;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int[][] jobs = new int[startTime.length][3];
        memo = new int[jobs.length];
        Arrays.fill(memo, -1);

        for (int i = 0; i < startTime.length; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }

        Arrays.sort(jobs, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });

        return dfs(jobs, 0);
    }

    private int dfs(int[][] jobs, int i) {
        if (i >= jobs.length) {
            return 0;
        }

                if (memo[i] != -1) {
            return memo[i];
        }

        int[] cur = jobs[i];

        // skip job
        int case1 = dfs(jobs, i + 1);

        // take job
        int case2 = jobs[i][2];

        int l = i + 1;
        int r = jobs.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int end = jobs[i][1];
            int start = jobs[mid][0];

            if (start < end) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        case2 += dfs(jobs, l);

        return memo[i] = Math.max(case1, case2);
    }
}