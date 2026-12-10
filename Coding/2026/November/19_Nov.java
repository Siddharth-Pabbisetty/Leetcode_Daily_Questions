// Daily Problem 19th November

class Solution {
    public int minimizeSum(int[] nums) {
        int[] small=new int[3];
        int[] neg=new int[3];
        Arrays.fill(small,Integer.MAX_VALUE);
        Arrays.fill(neg,Integer.MAX_VALUE);
        for(int i:nums)
        {
            solve(small,i);
            solve(neg,-i);
        }
        return Math.min(-neg[0]-small[2],Math.min(-neg[1]-small[1],-neg[2]-small[0]));
    }

    private void solve(int[] arr,int val)
    {
        if(val>=arr[2])
        {
            return;
        }
        int i=2;
        for(;i>0 && arr[i-1]>val;i--)
        {
            arr[i]=arr[i-1];
        }
        arr[i]=val;
    }
}