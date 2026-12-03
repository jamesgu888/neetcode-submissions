class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int[][] jobs = new int[startTime.length][3];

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

        int[] cur = jobs[i];

        // skip job
        int case1 = dfs(jobs, i + 1);

        // take job
        int case2 = jobs[i][2];
        while (i < jobs.length && cur[1] > jobs[i][0]) {
            i++;
        }
        case2 += dfs(jobs, i);

        return Math.max(case1, case2);
    }
}