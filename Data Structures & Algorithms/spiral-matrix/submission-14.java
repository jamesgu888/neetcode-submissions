class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int[][] dir = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int curDir = 0;
        int[] cur = new int[]{0, 0};
        boolean[][] used = new boolean[matrix.length][matrix[0].length];
        int count = matrix.length * matrix[0].length;
        
        while (count > 0) {
            int r = cur[0];
            int c = cur[1];

            res.add(matrix[r][c]);
            used[r][c] = true;
            count--;

            r = cur[0] + dir[curDir][0];
            c = cur[1] + dir[curDir][1];
            
            if (!inBounds(matrix, r, c) || used[r][c] == true) {
                curDir = (curDir + 1) % dir.length;
                r = cur[0] + dir[curDir][0];
                c = cur[1] + dir[curDir][1];
            }

            cur[0] = r;
            cur[1] = c;
        }

        return res;
    }

    private boolean inBounds(int[][] matrix, int r, int c) {
        return (r >= 0 && r < matrix.length) && (c >= 0 && c < matrix[0].length);
    }
}
