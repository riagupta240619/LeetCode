class Solution {
    int[][] directions = {{-1,0},{0,1}, {1,0}, {0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int max = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j] == 1) {
                    max = Math.max(max, dfs(grid, n, m, i,j));
                }
            }
        }
        return max;
    }
    public int dfs(int[][] grid, int n, int m, int row, int col){
        Queue<int[]> q= new LinkedList<>();
        q.offer(new int[]{row, col});
        grid[row][col] = 0;
        int temp = 1;
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr >=0 && nr<n && nc >=0 && nc < m && grid[nr][nc] == 1){
                    grid[nr][nc] = 0;
                    temp += dfs(grid, n, m , nr, nc);
                }
            }
        }
        return temp;
    }
}