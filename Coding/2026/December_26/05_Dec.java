class Solution {
    static String[] str=new String[128];
    static 
  {
        for (int i = 0; i < 26; i++)
        {
            str['a'+i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
        }
    }

    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(" ");
        for(char ch : s.toCharArray())
        {
            if(str[ch].indexOf(sb.charAt(sb.length() - 1)) >= 0)
            {
                sb.setLength(sb.length() - 1);
            }
            else
            {
                sb.append(ch);
            }
        }
        return sb.substring(1);
    }
}
