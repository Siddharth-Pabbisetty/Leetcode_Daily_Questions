class Solution {
    public long appealSum(String s) {
        int[] arr=new int[26];
        Arrays.fill(arr,-1);
        int n=s.length();
        long ans=0;
        for(int i=0;i<n;i++) 
        {
            int cnt=s.charAt(i)-'a';
            long start=i-arr[cnt];
            long end=n-i;
            ans+=start*end;
            arr[cnt]=i;
        }
        return ans;
    }
}
