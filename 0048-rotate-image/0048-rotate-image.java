class Solution {
    public void rotate(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;
        int k = c - 1;
        int[][] matrix1 = new int[r][c];
        for (int i = 0; i < matrix.length; i++) 
        {
            matrix1[i] = matrix[i].clone();
        }
        for(int i = 0; i<r; i++)
        {
            for(int j = c-1; j>=0; j--)
            {
                matrix[j][c-i-1] = matrix1[i][j];
            }
        }
    }
}