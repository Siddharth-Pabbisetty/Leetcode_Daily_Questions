// Daily Problem 20th November

class Solution {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int best=1,keep=1,bump=1,last=-10;
        for(int i:nums)
        {
            switch(i-last)
            {
                case 0 -> bump=keep+1;
                case 1 ->
                {
                    keep++;
                    bump++;
                }
                case 2 ->
                {
                    keep=bump+1;
                    bump=1;
                }
                default -> keep=bump=1;
            }
            best=Math.max(best,Math.max(keep,bump));
            last=i;
        }
        return best;
    }
}