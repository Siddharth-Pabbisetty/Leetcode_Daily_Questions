class Solution {
    public long subArrayRanges(int[] nums) 
    {
        return solve(nums)+solve(Arrays.stream(nums).map(x -> -x).toArray());
    }

    private long solve(int[] nums) 
    { 
        int n=nums.length;
        int top=0;
        int[] stack=new int[n+2]; 
        stack[0]=-1;
        long ans=0;
        for(int i=0;i<=n;i++) 
        {
            while(top>0 && (i==n || nums[stack[top]]<=nums[i])) 
            {
                int val1=stack[top--];
                int val2=stack[top];
                ans+=(long)nums[val1]*(val1-val2)*(i-val1);
            }
            stack[++top]=i;
        }
        return ans;
    }
}
