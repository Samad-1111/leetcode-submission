class Solution {
    public int maxProfit(int[] prices) {
        int max = 0,sum = 0,c = 0;
        int min = 999999;
        int n = prices.length;

        for(int i =0;i<n;i++){
            int pro = 0;
            if(prices[i] < min){
                min = prices[i];
            }
            pro = prices[i] - min;
            if(pro > max){
                max = pro;
            }
            if(i<n-1 && prices[i+1] < prices[i]){
                sum += max;
                min = 9999999;
                max = 0;
                c++;
            }
            if(i == n-1){
                sum+=max;
            }
        }
        return sum;
    }
}