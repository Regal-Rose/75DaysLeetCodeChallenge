class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int row = 1; row <= numRows; row++)
        {
            List<Integer> ansRow = new ArrayList<>();
            long value = 1;
            ansRow.add(1);
            for(int col = 1; col < row; col++)
            {
                value*= (row - col);
                value/= col;
                ansRow.add((int)value);
            }
            ans.add(ansRow);
        }
        return ans;
    }
}