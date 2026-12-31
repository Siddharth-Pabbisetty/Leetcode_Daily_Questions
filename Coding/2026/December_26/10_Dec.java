class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp=new HashMap<>();
        for (int i = operations.length-1;i>=0;i--)
        {
            mp.put(operations[i][0],mp.getOrDefault(operations[i][1],operations[i][1]));
        }
        for(int i=0;i<nums.length;i++)
        {    
          nums[i]=mp.getOrDefault(nums[i],nums[i]);
        }
        return nums;
    }
}
