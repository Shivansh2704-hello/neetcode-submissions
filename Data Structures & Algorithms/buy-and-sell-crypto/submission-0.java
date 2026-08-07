class Solution {
    public int maxProfit(int[] prices) {
        int minbuy=Integer.MAX_VALUE;
        int maxsell=Integer.MIN_VALUE;
        int profit=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<minbuy){
                minbuy=prices[i];
            }
            else if(prices[i]-minbuy>profit){
                profit=prices[i]-minbuy;
            }
            //profit=maxsell-minbuy;
        }return profit;
    }
}
