class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] pacific = new int[m][n];
        int[][] atlantic = new int[m][n];

        // Compute elements from which we flow into pacific
        for (int i=0; i<n; i++) {
            // All elements of Row 0
            dfs(0, i, heights, pacific);
        }
        for (int i=0; i<m; i++) {
            // All elements from column 0
            dfs(i, 0, heights, pacific);
        }

        // Compute elements from which we flow into atlantic
        for (int i=0; i<n; i++) {
            // All elements of last row
            dfs(m-1, i, heights, atlantic);
        }
        for (int i=0; i<m; i++) {
            // All elements from column m-1
            dfs(i, n-1, heights, atlantic);
        }

        List<List<Integer>> res = new ArrayList<>();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if (atlantic[i][j] == 1 && pacific[i][j] == 1) {
                    List<Integer> x = new ArrayList<>();
                    x.add(i);
                    x.add(j);
                    res.add(x);
                }
            }
        }

        return res;
    }

    private void dfs(int row, int col, int[][] heights, int[][] visited) {
        // Boundary check
        if(row<0 || row>=heights.length || col<0 || col>=heights[0].length) {
            return;
        }

        if(visited[row][col] == 1) {
            return;
        }

        visited[row][col]=1;

        int[][] dir = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };

        for(int i=0; i<dir.length; i++) {
            int nr = row+dir[i][0];
            int nc = col+dir[i][1];
            if (nr >= 0 && nr < heights.length && nc >= 0 && nc < heights[0].length && heights[nr][nc] >= heights[row][col]) {
                dfs(nr, nc, heights, visited);
            }
        }

    }
}
