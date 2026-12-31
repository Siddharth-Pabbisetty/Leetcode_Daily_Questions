class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String str:words) 
        {
            if(str.length()>s.length()-i) 
            {
              return false;
            }

            for(int j=0;j<str.length();j++) 
            {
                if(s.charAt(i)!=str.charAt(j)) 
                {
                  return false;
                }
                i++;
            }
            if(i==s.length()) 
            {
              return true;
            }
        }
        return false;
    }
}
