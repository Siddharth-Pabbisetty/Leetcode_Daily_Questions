// Daily Problem 17th November

class Solution {
    public int minimumChanges(String s, int k) {
        int n=s.length();
        int maxi=Integer.MAX_VALUE/2;
        int[][] cost=new int[n+1][n+1];
        for(int[] i:cost)
        {
            Arrays.fill(i,maxi);
        }
        for(int i=1;2*i<=n;i++)
        {
            for(int j=2*i;j<=n;j+=i)
            {
                for(int m=0,t=j;t<=n;m++,t++)
                {
                    cost[m][t]=Math.min(cost[m][t],peel(s,m,t,i));
                }
            }
        }

        int[] best=new int[n+1];
        Arrays.fill(best,maxi);
        best[0]=0;
        for(int i=1;i<k;i++)
        {
            int[] next=new int[n+1];
            Arrays.fill(next,maxi);
            for(int j=2*i;j<=n-2*(k-i);j++)
            {
                next[j]=extend(best,cost,j);
            }
            best=next;
        }
        return extend(best,cost,n);
    }

    private int peel(String s, int i, int j, int d)
    {
        int changes=0;
        for(;j-i>d;i+=d,j-=d)
        {
            for(int t=0;t<d;t++)
            {
                if(s.charAt(i+t)!=s.charAt(j-d+t))
                {
                    changes++;
                }
            }
        }
        return changes;
    }

    private int extend(int[] best, int[][] cost, int j)
    {
        return IntStream.rangeClosed(0,j-2).map(i->best[i]+cost[i][j]).min().getAsInt();
    }
}