class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // 00 -> 20 length - j;
        // 01 -> 10
        // 02 -> 00
        int x = n-1;
        for(int i = 0;i<n/2;i++){
            for(int j = i;j<x-i;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[x-j][i];
                matrix[x-j][i] = matrix[x-i][x-j];
                matrix[x-i][x-j] = matrix[j][x-i];
                matrix[j][x-i] = temp;
            }
        }
    }
}