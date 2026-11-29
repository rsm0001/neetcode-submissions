class Solution {
    public int uniquePaths(int m, int n) {
        if ((m > 1) && (n > 1)) {
            int m1 = (m - 1), n1 = (n - 1);
            Integer[][] paths = new Integer[m][n];
            for (int row=0; row < m; row++) { paths[row][n1] = 1; }
            for (int col=0; col < n; col++) { paths[m1][col] = 1; }
            for (int row=m1; row >= 0; row--) {
                for (int col=n1; col >= 0; col--) {
                    if (null == paths[row][col]) {
                        paths[row][col] = (paths[row+1][col] + paths[row][col+1]);
                    }
                }
            }
            return paths[0][0];
        }
        return 1;
    }
}
