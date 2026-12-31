class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] l=new int[n];
        int[] r=new int[n]; 
        Arrays.fill(l,1);
        Arrays.fill(r,1);
        for(int i=1;i<n;i++)
        {
            if(nums[i-1]<=nums[i])
            {
                l[i]=l[i-1]+1;
            }
        }
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<=nums[i+1])
            {
                r[i]=r[i+1]+1;
            }
        }
        int ans=Math.min(Arrays.stream(l).max().getAsInt()+1,n);  
        for(int i=1;i<n-1;i++)
        {
            if(nums[i-1]<=nums[i+1])
            {
                ans=Math.max(ans,l[i-1]+1+r[i+1]);
            }
        }
        return ans;
    }
}
