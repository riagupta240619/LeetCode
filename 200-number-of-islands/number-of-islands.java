class Solution {
    int[][] dir = {{-1,0}, {0,-1}, {0, 1}, {1, 0}};
    public int numIslands(char[][] grid) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j] == '1') {
                    bfs(grid,n, m, i, j);
                    count++;
                }
            }
        }
        return count;
    }
    public void bfs(char[][] grid, int n, int m, int row, int col){
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row, col});
        grid[row][col] = '0';
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[] d : dir){
                int x = d[0] + r;
                int y = d[1] + c;
                if(x>=0 && y>=0 && x<n && y<m && grid[x][y] == '1'){
                    bfs(grid, n, m, x, y);
                    grid[x][y] = '0';
                }
            }
        }
    }
}