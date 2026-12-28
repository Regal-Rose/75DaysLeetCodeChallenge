class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int ans = nums[0];
        int pre = 0, suf = 0;
        for(int i = 0; i < n; i++)
        {
            pre = nums[i] * (pre == 0 ? 1 : pre);
            suf = nums[n-i-1] * (suf == 0 ? 1 : suf);
            ans = Math.max(ans, Math.max(pre,suf));
        }
        return ans;
    }
}