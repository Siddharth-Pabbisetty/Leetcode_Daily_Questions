class Solution {
    public int[][] findFarmland(int[][] land) {
        int r=land.length;
        int c=land[0].length;
        List<int[]> ls=new ArrayList<>();
        for(int i=0;i<r;i++) 
        {
            for(int j=0;j<c;j++) 
            {
                if(land[i][j]==1) 
                {  
                    int row=i;
                    int col=j;
                    for(;row<r && land[row][j]==1;row++) 
                    {
                        for(col=j;col<c && land[row][col]==1;col++) 
                        {
                            land[row][col]=0;
                        }
                    }
                    ls.add(new int[]{i,j,row-1,col-1});
                }
            }
        }
        return ls.toArray(new int[0][]);
    }
}
