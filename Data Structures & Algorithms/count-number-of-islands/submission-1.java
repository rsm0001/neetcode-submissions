class Solution {
    private void dfs(char[][] grid, int row, int col) {
        grid[row][col] = '2';
        if ((row >= 1) && ('1' == grid[row-1][col])) {
            dfs(grid, (row-1), col);
        }
        if ((col >= 1) && ('1' == grid[row][col-1])) {
            dfs(grid, row, (col-1));
        }
        if ((col < (grid[0].length-1)) && ('1' == grid[row][col+1])) {
            dfs(grid, row, (col+1));
        }
        if ((row < (grid.length-1)) && ('1' == grid[row+1][col])) {
            dfs(grid, (row+1), col);
        }
        return;
    }

    public int numIslands(char[][] grid) {
        int count = 0;
        for (int row=0; row < grid.length; row++) {
            for (int col=0; col < grid[0].length; col++) {
                if ('1' == grid[row][col]) {
                    dfs(grid, row, col);
                    count++;
                }
            }
        }
        return count;
    }
}
