// Daily Problem 11th November

class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        return Math.max(solve(need1, cost1, need2, cost2, costBoth), solve(need2, cost2, need1, cost1, costBoth));
    }

    private long solve(long needA, int costA, long needB, int costB, int costBoth) {
        int a=Math.min(costA,costBoth);
        int b=Math.min(costB,costBoth-a);
        return needA*a+needB*b;
    }
}