class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int m=n+1;
        double[] arr=new double[m];
        arr[0]=arr[n]=Double.NaN;  
        for(int i=1;i<n;i++)
        {
            arr[i]=nums[i]-nums[i-1];
        }

        int[] l=new int[m];
        int[] r=new int[m];
        Arrays.fill(l,1);
        Arrays.fill(r,1);
        for(int i=1;i<m;i++)
        {
            if(arr[i]==arr[i-1])
            {
                l[i]=l[i-1]+1;
            }
        }
        for(int i=m-2;i>=0;i--)
        {
            if(arr[i]==arr[i+1])
            {
                r[i]=r[i+1]+1;
            }
        }

        int ans=Arrays.stream(l).max().getAsInt() + 1; 
        for(int i=1;i<m-2;i++) 
        {
            double val=arr[i]+arr[i+1];  
            int left=2*arr[i-1]==val?l[i-1]:0;
            int right=2*arr[i+2]==val?r[i+2]:0;
            ans=Math.max(ans,left+right+2);
        }

        return Math.min(ans,n-1)+1;
    }
}
