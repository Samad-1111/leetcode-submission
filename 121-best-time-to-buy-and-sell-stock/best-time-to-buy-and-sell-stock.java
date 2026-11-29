class Solution {
    public int maxProfit(int[] prices) {
        int min = 999999,max = 0;
        int n = prices.length;
        for(int i =0;i<n;i++){
            int profit = 0;
            if(prices[i] < min){
                min = prices[i];
            }
            profit = prices[i] - min;
            if(profit > max){
                max = profit;
            }
        }return max;
    }
}