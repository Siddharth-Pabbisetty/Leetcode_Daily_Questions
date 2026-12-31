import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] price=new long[n+1];
        long[] costs=new long[n+1];

        for(int i=0;i<n;i++) 
        {
            price[i+1]=price[i]+nums[i];
            costs[i+1]=costs[i]+cost[i];
        }

        long[] ans=new long[n+1];
        Arrays.fill(ans,Long.MAX_VALUE);
        ans[0]=0;
        for(int i=0;i<n;i++) 
        {
            long base=ans[i]+k*(costs[n]-costs[i]);
            for(int j=i+1;j<=n;j++) 
            {
                long candidate=base+price[j]*(costs[j]-costs[i]);
                ans[j]=Math.min(ans[j],candidate);
            }
        }

        return ans[n];
    }
}
