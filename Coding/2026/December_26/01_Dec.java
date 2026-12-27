// Daily Problem 1st December

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);
        long abc=lcm(ab,c);
        long l=1;
        long h=2000000000L;

        while(l<h)
        {
            long mid=l+(h-l)/2;
            long freq=mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;
            if(freq<n)
            {
                l=mid+1;
            }
            else
            {
                h=mid;
            }
        }
        return (int)l;
    }

    long lcm(long x,long y)
    {
        return x/gcd(x,y)*y;
    }

    long gcd(long x,long y)
    {
        if(y==0)
        {
            return x;
        }
        return gcd(y,x%y);
    }
}