class Solution {
    public int maxProfit(int[] prices) {
        int m = 0;
        int n = prices.length;
        int curr_min = prices[0];
        int profit =0;
        for(int i=0;i<n;i++){
            curr_min= Math.min(prices[i],curr_min);
            profit=(prices[i]-curr_min);
            m=Math.max(profit,m);
        }
        return m;
    }
}
