class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int[][] directions = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int fresh = 0;
        int minutes = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[] {i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();

                for (int[] dir : directions) {
                    int newR = cur[0] + dir[0];
                    int newC = cur[1] + dir[1];

                    if (newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length
                        && grid[newR][newC] == 1) {
                        grid[newR][newC] = 2;
                        fresh--;
                        queue.offer(new int[] {newR, newC});
                    }
                }
            }

            minutes++;
        }

        return (fresh > 0) ? -1 : minutes;
    }
}
