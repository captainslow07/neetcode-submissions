class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int i=0; i<grid.length; i++) {
            for (int j=0; j<grid[0].length; j++) {
                int ch = grid[i][j];
                if (ch!='0') {
                    int area = discover(grid, i, j, grid.length, grid[0].length);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }

    private int discover(int[][] grid, int row, int col, int rowMax, int colMax) {
        int area = 0;
        if (grid[row][col] == 1) {
            // Mark as visited
            grid[row][col] = 0;
            area++;
            // Check adjacent indexes
            if (isValidIndex(grid, row+1, col) && grid[row+1][col] == 1) {
                area+=discover(grid, row+1, col, rowMax, colMax);
            }
            if (isValidIndex(grid, row-1, col) && grid[row-1][col] == 1) {
                area+=discover(grid, row-1, col, rowMax, colMax);
            }
            if (isValidIndex(grid, row, col+1) && grid[row][col+1] == 1) {
                area+=discover(grid, row, col+1, rowMax, colMax);
            }
            if (isValidIndex(grid, row, col-1) && grid[row][col-1] == 1) {
                area+=discover(grid, row, col-1, rowMax, colMax);
            }
        }
        return area;
    }

    private boolean isValidIndex(int[][] grid, int row, int col) {
        return row>=0 && row<grid.length && col>=0 && col<grid[0].length;
    }
}
