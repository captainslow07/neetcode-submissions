class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        if (m==1 || n==1) return;
        int[][] visited = new int[m][n];

        // Row 0
        for (int i=0; i<n; i++) {
            if (board[0][i] == 'O') {
                dfs(0, i, board, visited);
            }
        }
        // Column 0
        for (int i=0; i<m; i++) {
            if (board[i][0] == 'O') {
                dfs(i, 0, board, visited);
            }
        }
        // Row m-1
        for (int i=0; i<n; i++) {
            if (board[m-1][i] == 'O') {
                dfs(m-1, i, board, visited);
            }
        }
        // Column n-1
        for (int i=0; i<m; i++) {
            if (board[i][n-1] == 'O') {
                dfs(i, n-1, board, visited);
            }
        }

        for(int i=1; i<m-1; i++) {
            for (int j=1; j<n-1; j++) {
                if (board[i][j] == 'O' && visited[i][j] == 0) {
                    board[i][j] = 'X';
                }
            }
        }
        
    }

    private void dfs(int row, int col, char[][] board, int[][] visited) {
        // Boundary check
        if(row<0 || row>=board.length || col<0 || col>=board[0].length) {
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
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && board[nr][nc] == 'O') {
                dfs(nr, nc, board, visited);
            }
        }
    }
}
