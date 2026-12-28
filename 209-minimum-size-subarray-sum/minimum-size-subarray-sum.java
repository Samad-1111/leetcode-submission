class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0, r = 0;
        int sum = 0,len = 0;
        int min = Integer.MAX_VALUE;
        
        while(r < nums.length){
            sum += nums[r];
            while(sum >= target){
                len = r-l+1;
                sum = sum - nums[l];
                l++;
                min = Math.min(min,len);
            }
            r++;
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}