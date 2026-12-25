class Solution {
    public int maxProfit(int[] prices) {

        int profit=0;
        int buy=prices[0];
        int r=0;
        while(r<prices.length){
            if(prices[r]<buy)
            {
                buy = prices[r];
            }

            profit=Math.max((prices[r]-buy), profit);
            r++;
        }

       return profit;
        
    }
}