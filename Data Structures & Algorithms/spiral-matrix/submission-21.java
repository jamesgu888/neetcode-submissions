class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int left = 0, top = 0, right = matrix[0].length - 1, bottom = matrix.length - 1;
        List<Integer> res = new ArrayList<>();

        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                res.add(matrix[i][right]);
            }
            right--;

            if (left > right || top > bottom) {
                break;
            }

            for (int i = right; i >= left; i--) {
                res.add(matrix[bottom][i]);
            }
            bottom--;

            for (int i = bottom; i >= top; i--) {
                res.add(matrix[i][left]);
            }
            left++;

            System.out.println(left + " | " + right + ", " + top + " | " + bottom);
        }

        return res;
    }
}
