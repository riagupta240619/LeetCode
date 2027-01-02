class Solution {
    int[][] directions = {
        {-1,0}, {0,-1}, {1,0}, {0,1}
    };

    public void solve(char[][] board) {
        int n = board.length;
        if(n == 0) return;

        int m = board[0].length;

        // First and last columns
        for(int i = 0; i < n; i++) {
            if(board[i][0] == 'O')
                bfs(board, i, 0);

            if(board[i][m-1] == 'O')
                bfs(board, i, m-1);
        }

        // First and last rows
        for(int j = 0; j < m; j++) {
            if(board[0][j] == 'O')
                bfs(board, 0, j);

            if(board[n-1][j] == 'O')
                bfs(board, n-1, j);
        }

        // Final conversion
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == 'O')
                    board[i][j] = 'X';

                else if(board[i][j] == '#')
                    board[i][j] = 'O';
            }
        }
    }

    public void bfs(char[][] board, int row, int col) {
        int n = board.length;
        int m = board[0].length;

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{row, col});
        board[row][col] = '#';

        while(!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            for(int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr >= 0 && nr < n &&
                   nc >= 0 && nc < m &&
                   board[nr][nc] == 'O') {

                    board[nr][nc] = '#';
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }
}