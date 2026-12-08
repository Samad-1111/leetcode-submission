class Solution {
    public int[] getAverages(int[] nums, int k) {
        
        int n = nums.length;
        long sum = 0;
        int[] avg = new int[n];
        Arrays.fill(avg,-1);

        if(2*k + 1 > nums.length) return avg;
        
        for(int i = 0;i< 2 * k + 1;i++){
            sum += nums[i];
        }
        avg[k] =(int) (sum/(2*k+1));

        for(int i = 2 *k + 1;i<n;i++){
            sum = sum - nums[i-(2*k+1)] + nums[i];
            avg[i-k] =(int) (sum/(2*k+1));
        }
        return avg;
    }
}