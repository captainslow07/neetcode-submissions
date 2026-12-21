class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int freshFruits = 0;

        for(int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (grid[i][j]==2) {
                    q.offer(new int[]{i, j, 0});
                }
                if (grid[i][j] == 1) {
                    freshFruits++;
                }
            }
        }

        if (freshFruits==0) return 0;
        if (q.isEmpty() && freshFruits!=0) return -1;

        int[][] directions = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };

        int minTime = 0;

        while(!q.isEmpty()) {
            int[] x = q.poll();

            int r=x[0], c=x[1], time=x[2];

            minTime = Math.max(minTime, time);

            for(int i=0; i<directions.length; i++) {
                int nr = r+directions[i][0];
                int nc = c+directions[i][1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                    grid[nr][nc]=2;
                    freshFruits--;
                    q.offer(new int[]{nr, nc, time+1});
                }
            }
        }

        return freshFruits==0? minTime:-1;
    }
}
