class Solution {

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] arr=new int[n];
        for(int[] i:edges) 
        {
            arr[i[1]]|=1<<i[0];
        }

        int[] f=new int[1<<n];
        java.util.Arrays.fill(f,-1);
        f[0]=0;
        for(int i=0;i < 1<<n;i++) 
        {
            if(f[i]==-1) 
            {
                continue;
            }
            int pos=Integer.bitCount(i)+1;
            for(int j=0;j<n;j++) 
            {
                if(((i>>j)&1)==1 || (i&arr[j])!=arr[j]) 
                {
                    continue;
                }
                int t = i|(1<<j);
                f[t]=Math.max(f[t],f[i]+pos*score[j]);
            }
        }
        return f[(1<<n)-1];
    }
}
