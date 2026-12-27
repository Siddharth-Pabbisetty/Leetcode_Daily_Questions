// Daily Problem 27th November

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int[] factors = Arrays.stream(items).mapToInt(item -> item[0]).toArray();
        int[] prices = Arrays.stream(items).mapToInt(item -> item[1]).toArray();
        int top = Arrays.stream(factors).max().getAsInt();
        int[] arr=new int[top+1];
        int[] gains=new int[top+1];
        for(int i:factors)
        {
            arr[i]++;
        }
        for(int i=1;i<=top;i++)
        {
            for(int j=i;j<=top;j+=i)
            {
                gains[i]+=arr[j];
            }
        }

        int cheapest=Arrays.stream(prices).min().getAsInt();
        int[] best=new int[budget+1];
        Arrays.setAll(best, money -> money / cheapest);
        for (int[] i:items)
        {
            int factor=i[0];
            int price = i[1];
            int gain=gains[factor];
            if(gain>price/cheapest)
            {
                for(int j=budget;j>=price;j--)
                {
                    best[j]=Math.max(best[j],best[j-price]+gain);
                }
            }
        }
        return best[budget];
    }
}