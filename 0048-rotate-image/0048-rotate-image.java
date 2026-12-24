class Solution {
    public void rotate(int[][] matrix) {
        int r = matrix.length, temp = 0;
        int c = matrix[0].length;
        for (int i = 0; i < r; i++) 
        {
            for(int j = i+1; j<c; j++)
            { 
                temp = matrix[j][i];
                matrix[j][i] = matrix[i][j];
                matrix[i][j] = temp;
            }

        }
        for(int i = 0; i<r ; i++)
        {
            for(int j = 0; j<c/2; j++)
            {
                temp = matrix[i][j];
                matrix[i][j] = matrix[i][c-j-1];
                matrix[i][c-j-1] = temp;
            }
        }
    }
}