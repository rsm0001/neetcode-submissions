class Solution {
    public void setZeroes(int[][] matrix) {
        boolean[] rows = new boolean[matrix.length];
        boolean[] cols = new boolean[matrix[0].length];
        for (int row=0; row < matrix.length; row++) {
            for (int col=0; col < matrix[0].length; col++) {
                if (0 == matrix[row][col]) { rows[row] = true; cols[col] = true; }
            }
        }
        for (int row=0; row < matrix.length; row++) {
             if (rows[row]) {
                for (int col=0; col < matrix[0].length; col++) {
                    matrix[row][col] = 0;
                }
             }
        }
        for (int col=0; col < matrix[0].length; col++) {
            if (cols[col]) {
                for (int row=0; row < matrix.length; row++) {
                    matrix[row][col] = 0;
                }
            }
        }
        return;
    }
}
