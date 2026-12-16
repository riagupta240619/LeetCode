class Solution {
    int[][] dir = {{0,1}, {1,0}};
    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> list = new ArrayList<>();
        int n = land.length, m = land[0].length;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(land[i][j] == 1){
                    bfs(land, list, n,m, i, j);
                }
            }
        }
        int[][] res = new int[list.size()][4];
        int idx = 0;
        for(List<Integer> pair : list){
            for(int j = 0;j<4;j++){
                res[idx][j] = pair.get(j);
            }
            idx++;
        }
        return res;
    }
    public void bfs(int[][] land, List<List<Integer>> list, int n, int m, int r, int c){
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r,c});
        int smallest_x = r, smallest_y = c;
        int largest_x = r, largest_y = c;
        land[r][c] = 0;
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];
            largest_x = Math.max(largest_x, row);
            largest_y = Math.max(largest_y, col);
            for(int[] d : dir){
                int x = d[0] + row;
                int y = d[1] + col;
                if(x>=0 && x<n && y>=0 && y<m && land[x][y] == 1){
                    q.offer(new int[]{x,y});
                    land[x][y] = 0;
                }
            }
        }
        list.add(Arrays.asList(smallest_x, smallest_y, largest_x, largest_y));
    } 
}