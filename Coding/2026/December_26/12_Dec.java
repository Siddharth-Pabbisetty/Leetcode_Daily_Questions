class Solution {
    public long maxProduct(int[] nums) {
        long a=0;
        long b=0;  
        for(int i:nums) 
        {
            i=Math.abs(i);
            if(i>a) 
            {
                b=a;
                a=i;
            } 
            else if(i>b) 
            {
                b=i;
            }
        }
        return a*b*100000;
    }
}
