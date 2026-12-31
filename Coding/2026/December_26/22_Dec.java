class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()) 
        {
          freq[ch-'a']++;
        }
        List<Integer> ls=new ArrayList<>();
        for(int i:freq)
        {
            if(i>0) 
            {
              ls.add(i);
            }
        }
        Collections.sort(ls);
        int rem=Math.max(0,ls.size()-k);
        int ans=0;
        for(int i=0;i<rem;i++) 
        {
          ans+=ls.get(i);
        }

        return ans;
    }
}
