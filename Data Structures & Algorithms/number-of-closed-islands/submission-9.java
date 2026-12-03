class Solution {
    int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int closedIsland(int[][] grid) {
        int res = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    res += bfs(grid, i, j);
                }
            }
        }

        return res;
    }

    private int bfs(int[][] grid, int r, int c) {
        boolean enclosed = true;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{r, c});
        grid[r][c] = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();

                for (int[] dir : dirs) {
                    int newR = cur[0] + dir[0];
                    int newC = cur[1] + dir[1];

                    if (newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length) {
                        if (grid[newR][newC] == 0) {
                            queue.offer(new int[]{newR, newC});
                            System.out.println("added: " + newR + ", " + newC);
                            grid[newR][newC] = 1;
                        }
                    } else {
                        enclosed = false;
                    }
                }
            }
        }

        return (enclosed) ? 1 : 0;
    }
}