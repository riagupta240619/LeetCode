class Solution {
    int[][] directions = {{-1,0}, {0,-1}, {1,0}, {0,1}};
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        int initial = image[sr][sc];
        if(initial == color) return image;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sr, sc});
        image[sr][sc] = color;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int[] dir : directions){
                    int nr = r + dir[0];
                    int nc = c + dir[1];
                    if(nr >=0 && nr<n && nc>=0 && nc <m && image[nr][nc] == initial){
                        q.offer(new int[]{nr,nc});
                        image[nr][nc] = color;
                    }
                }
            }
        }
        return image;
    }
}