class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int[] states = new int[numCourses];
        
        for (int[] prereq : prerequisites) {
            map.putIfAbsent(prereq[0], new ArrayList<>());
            map.putIfAbsent(prereq[1], new ArrayList<>());
            map.get(prereq[1]).add(prereq[0]);
        }

        for (int course : map.keySet()) {
            if (states[course] == 2) continue;
            if (!dfs(map, course, states)) return false;
        }

        return true;
    }

    private boolean dfs(Map<Integer, List<Integer>> map, int cur, int[] states) {
        if (states[cur] == 2) return true;

        states[cur] = 1;
        for (int course : map.get(cur)) {
            if (states[course] == 1) return false;

            if (!dfs(map, course, states)) return false;
        }

        states[cur] = 2;
        return true;
    }
}
