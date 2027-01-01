class Solution {

    int[][] directions = {
        {1,0}, {0,1}, {0,-1}, {-1,0}
    };

    public int[][] updateMatrix(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int[][] res = new int[n][m];

        Queue<int[]> q = new LinkedList<>();

        // Step 1: Add all zeroes as sources

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid[i][j] == 0) {
                    res[i][j] = 0;
                    q.offer(new int[]{i,j});
                }
                else {
                    res[i][j] = -1;
                }
            }
        }

        // Step 2: Multi-source BFS

        while(!q.isEmpty()) {

            int[] curr = q.poll();

            int row = curr[0];
            int col = curr[1];

            for(int[] dir : directions) {

                int new_row = row + dir[0];
                int new_col = col + dir[1];

                if(new_row >= 0 && new_row < n &&
                   new_col >= 0 && new_col < m &&
                   res[new_row][new_col] == -1) {

                    res[new_row][new_col] =
                        res[row][col] + 1;

                    q.offer(new int[]{new_row,new_col});
                }
            }
        }

        return res;
    }
}