class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>(); // course -> prerequisites
        int[] states = new int[numCourses];
        List<Integer> res = new ArrayList<>();

        for (int[] prereq : prerequisites) {
            map.putIfAbsent(prereq[0], new ArrayList<>());
            map.putIfAbsent(prereq[1], new ArrayList<>());
            map.get(prereq[0]).add(prereq[1]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(map, i, states, res)) return new int[0];
        }

        int[] arr = new int[res.size()];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = res.get(i);
        }

        return arr;
    }

    private boolean dfs(Map<Integer, List<Integer>> map, int course, int[] states, List<Integer> res) {
        if (states[course] == 2) return true;

        states[course] = 1;
        for (int next : map.getOrDefault(course, List.of())) {
            if (states[next] == 1) return false;
            if (!dfs(map, next, states, res)) return false;
        }

        states[course] = 2;
        res.add(course);
        return true;
    }
}
