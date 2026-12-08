class Solution {
    public double findMaxAverage(int[] nums, int k) {
        //int max = Integer.MIN_VALUE;
        double sum = 0;
        double avg = 0.0;
        for(int i =0;i<k;i++){
            sum += nums[i];
        }
        avg = sum/k;

        for(int i = k;i<nums.length;i++){
            sum = sum - nums[i-k] + nums[i];
            avg = Math.max(avg,sum/k);
        }return avg;
    }
}