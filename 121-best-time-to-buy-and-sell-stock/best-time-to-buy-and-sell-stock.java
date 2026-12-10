class Solution {
    public int maxProfit(int[] prices) {
       int n =prices.length;
       int left =0;//buy
       int right =1;//sell
       int maxProfit = 0;
       while(right<n){
        if(prices[right]>prices[left]){
            int profit = prices[right]-prices[left];
            maxProfit = Math.max(profit,maxProfit);
        }else{
            left =right;
        }
        right++;
       }
       return maxProfit;
    }
}