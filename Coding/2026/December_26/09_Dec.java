class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] b=new boolean[128][128];
        for(int i=0;i<128;i++) 
        {
            b[i][i]=true;
        }
        for(char[] ch:mappings) 
        {
            b[ch[0]][ch[1]] = true;
        }

        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++) 
        {
            int j=0;
            while(j<m && b[sub.charAt(j)][s.charAt(i+j)]) 
            {
                j++;
            }
            if(j==m) 
            {
              return true;
            }
        }
        return false;
    }
}
