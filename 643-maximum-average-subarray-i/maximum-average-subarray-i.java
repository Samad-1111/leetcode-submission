class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = Integer.MIN_VALUE;
        double sum =0;
        double avg = 0;

        for(int i =0;i<k;i++){
            sum += nums[i];
        }
            avg = sum / k;
            max = Math.max(max,avg);

        for(int i = 1;i<=nums.length-k;i++){
            sum -= nums[i-1];
            sum += nums[i+k-1];
            avg = sum / k;
            max = Math.max(max,avg);

        }return max;
    }
}