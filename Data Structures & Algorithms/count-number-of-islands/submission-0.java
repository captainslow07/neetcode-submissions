class Solution {
    public int numIslands(char[][] grid) {
        int numIslands = 0;
        for (int i=0; i<grid.length; i++) {
            for (int j=0; j<grid[0].length; j++) {
                char ch = grid[i][j];
                if (ch!='0') {
                    discover(grid, i, j, grid.length, grid[0].length);
                    numIslands++;
                }
            }
        }
        return numIslands;
    }

    private void discover(char[][] grid, int row, int col, int rowMax, int colMax) {
        if (grid[row][col] == '1') {
            // Mark as visited
            grid[row][col] = '0';
            // Check adjacent indexes
            if (isValidIndex(grid, row+1, col) && grid[row+1][col] == '1') {
                discover(grid, row+1, col, rowMax, colMax);
            }
            if (isValidIndex(grid, row-1, col) && grid[row-1][col] == '1') {
                discover(grid, row-1, col, rowMax, colMax);
            }
            if (isValidIndex(grid, row, col+1) && grid[row][col+1] == '1') {
                discover(grid, row, col+1, rowMax, colMax);
            }
            if (isValidIndex(grid, row, col-1) && grid[row][col-1] == '1') {
                discover(grid, row, col-1, rowMax, colMax);
            }
        }
    }

    private boolean isValidIndex(char[][] grid, int row, int col) {
        return row>=0 && row<grid.length && col>=0 && col<grid[0].length;
    }
}
