class Solution {
    private void rotate(int[][] matrix, int dim, int row, int rowinc, int colinc) {
        int[] rows = new int[4], cols = new int[4], temp = new int[4];
        rows[0] = (row + rowinc); cols[0] = (0 + colinc);
        rows[1] = (0 + rowinc); cols[1] = ((dim - 1 - row) + colinc);
        rows[2] = ((dim - 1 - row) + rowinc); cols[2] = ((dim - 1) + colinc);
        rows[3] = ((dim - 1) + rowinc); cols[3] = (row + colinc);
        for (int i=0; i < 4; i++) { temp[i] = matrix[rows[i]][cols[i]]; }
        for (int i=0; i < 4; i++) {
            int j = ((0 == i) ? 3 : (i-1));
            matrix[rows[i]][cols[i]] = temp[j];
        }
        return;
    }

    private void rotate(int[][] matrix, int dim, int row, int col) {
        for (int i=1; i < dim; i++) {
            rotate(matrix, dim, (i - 1), row, col);
        }
        return;
    }

    public void rotate(int[][] matrix) {
        int maxdim = matrix.length;
        int mindim = (2 + (maxdim % 2));
        int row = 0, col = 0;
        for (int dim=maxdim; dim >= mindim; dim--,dim--) {
            rotate(matrix, dim, row, col);
            row++; col++;
        }
        return;
    }
}
