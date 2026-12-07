class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // ---- Binary search on rows ----
        int top = 0;
        int bottom = rows - 1;
        int row = -1;

        while (top <= bottom) {
            int mid = top + (bottom - top) / 2;

            if (target >= matrix[mid][0] && target <= matrix[mid][cols - 1]) {
                row = mid;
                break; // row found
            } else if (target > matrix[mid][cols - 1]) {
                top = mid + 1;
            } else {
                bottom = mid - 1;
            }
        }

        if (row == -1) return false;

        // ---- Binary search inside the row ----
        int left = 0;
        int right = cols - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (matrix[row][mid] == target) {
                return true;
            } else if (matrix[row][mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}
