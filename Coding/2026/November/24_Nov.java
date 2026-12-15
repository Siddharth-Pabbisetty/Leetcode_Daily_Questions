// Daily Problem 24th November

class Solution {
    public int maxLength(int[] nums) {
        int best=2,left=0,prod=1;
        for(int i=0;i<nums.length;i++)
        {
            int val=nums[i];
            while(gcd(prod,val)>1)
            {
                prod/=nums[left++];
            }
            prod*=val;
            best=Math.max(best,i-left+1);
        }
        return best;
    }

    private int gcd(int a, int b)
    {
        if(b==0)
        {
            return a;
        }
        return gcd(b,a%b);
    }
}