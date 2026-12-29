class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length, left = 0, right = n-1;
        int mid = 0;
        int ans = -1;
        while(left <= right)
        {
            mid = left + (right - left) / 2;
            if(target == nums[mid])
            { 
                ans = mid;
                break;
            }
            else if(target < nums[mid])
                right = mid-1;
            else
                left = mid + 1;
        }
        return ans;
    }
}
