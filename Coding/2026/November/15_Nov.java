// Daily Problem 15th November

class Solution {
    private int MOD=1000000007;
    public int numOfSubarrays(int[] arr) {
        Arrays.parallelPrefix(arr,Integer::sum);
        long len=Arrays.stream(arr).map(i->i&1).sum();
        return (int)(len*(arr.length+1-len)%MOD);
    }
}