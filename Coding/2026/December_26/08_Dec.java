class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ans=0;
        long total=0;
        long left=0;
        long best=Long.MAX_VALUE;
        for(int i:nums)
        {
            total+=i;
        }
        for(int i=0;i<n;i++) 
        {
            left+=nums[i];
            long diff=Math.abs(left/(i+1)-(total-left)/Math.max(n-i-1,1));
            if(diff<best) 
            {
                best=diff;
                ans=i;
            }
        }
        return ans;
    }
}
