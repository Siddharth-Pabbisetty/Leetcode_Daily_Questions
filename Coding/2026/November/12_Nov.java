// Daily Problem 12th November

class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int ans=1;
        int l=1,r=1;
        for(int i=1;i<nums.length;i++)
        {
            l=nums[i-1]<nums[i]?l+1:1;
            r=nums[i-1]>nums[i]?r+1:1;
            ans=Math.max(ans,Math.max(l,r));
        }
        return ans;
    }
}