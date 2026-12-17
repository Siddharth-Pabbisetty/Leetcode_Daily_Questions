// Daily Problem 26th November

class Solution {
    public boolean canAliceWin(int n) {
        int move=0;
        int pile=10;

        while(n>=pile)
        {
            n-=pile--;
            move^=1;
        }
        return (move&1)==1;
    }
}