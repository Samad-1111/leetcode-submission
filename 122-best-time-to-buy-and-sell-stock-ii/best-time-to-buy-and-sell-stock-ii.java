class Solution {
    public int maxProfit(int[] prices) {
        int max = 0,sum = 0,c = 0;
        int min = 999999;
        int n = prices.length;

        for (int i = 1; i < n; i++) {
            if (prices[i] > prices[i-1]) {
                sum += prices[i] - prices[i-1];
            }
        }
        return sum;
    }
}