class Solution {
    private class Point {
        public int r = 0, c = 0;
        public Point(int r, int c) { this.r= r; this.c = c; }
    }

    private void printRow(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=0; i < n; i++) {
            reslist.add(matrix[pt.r][pt.c++]);
        }
        return;
    }

    private void printCol(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=0; i < m; i++) {
            reslist.add(matrix[pt.r++][pt.c]);
        }
        return;
    }

    private void printRight(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=1; i < n; i++) {
            reslist.add(matrix[pt.r][pt.c++]);
        }
        return;
    }

    private void printDown(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=1; i < m; i++) {
            reslist.add(matrix[pt.r++][pt.c]);
        }
        return;
    }

    private void printLeft(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=1; i < n; i++) {
            reslist.add(matrix[pt.r][pt.c--]);
        }
        return;
    }

    private void printUp(int[][] matrix, Point pt, int m, int n, List<Integer> reslist) {
        for (int i=1; i < m; i++) {
            reslist.add(matrix[pt.r--][pt.c]);
        }
        pt.r++; pt.c++;
        return;
    }

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> reslist = new ArrayList<>();
        int m = matrix.length;
        int n = ((m > 0) ? matrix[0].length : 0);
        Point pt = new Point(0, 0);
        while (Math.min(m, n) > 0) {
            if (1 == Math.min(m, n)) {
                if (1 == m) { printRow(matrix, pt, m, n, reslist); }
                else { printCol(matrix, pt, m, n, reslist); }
            } else {
                printRight(matrix, pt, m, n, reslist);
                printDown(matrix, pt, m, n, reslist);
                printLeft(matrix, pt, m, n, reslist);
                printUp(matrix, pt, m, n, reslist);
            }
            m -= 2; n -= 2;
        }
        return(reslist);
    }
}
