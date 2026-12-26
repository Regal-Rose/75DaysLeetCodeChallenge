class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int count1 = 0, count2 = 0;
        int candidate1 = nums[0], candidate2 = nums[0];
        for(int n: nums)
        {
            if(n == candidate1)
                count1++;
            else if(n == candidate2)
                count2++;
            else if(count1 == 0)
            {
                candidate1 = n;
                count1++;
            }
            else if(count2 == 0)
            {
                candidate2 = n;
                count2++;
            }
            else
            {
                count1--;
                count2--;
            }
        }
        int verified1 = 0, verified2 = 0;
        int min = nums.length / 3;
        for(int n : nums)
        {
            if(n == candidate1)
                verified1++;
            else if(n == candidate2)
                verified2++;
        }
        if(verified1 > min)
            ans.add(candidate1);
        if(verified2 > min)
            ans.add(candidate2);
        return ans;
    }
}