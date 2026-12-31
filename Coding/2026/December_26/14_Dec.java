class Solution {
    public int countPyramids(int[][] grid) {
        int[][] flipped=grid.clone();
        Collections.reverse(Arrays.asList(flipped));
        return solve(grid)+solve(flipped);
    }

    private int solve(int[][] arr) 
  {
        int n=arr[0].length;
        int ans=0;
        int[] prev=new int[n];
        int[] curr=new int[n];
        for(int[] i:arr) 
        {
            curr[0]=i[0];
            curr[n-1]=i[n-1];
            for(int j=1;j<n-1;j++) 
            {
                int above=Math.min(prev[j],Math.min(prev[j-1],prev[j+1]));
                curr[j]=i[j]*(above+1);
                ans+=i[j]*above;
            }
            int[] tmp=prev;
            prev=curr;
            curr=tmp;
        }
        return ans;
    }
}
