class Solution {
    public long[] findPrefixScore(int[] nums) {
        long  p =0, max = 0;
        long[] res = new long[nums.length];

        for(int i =0;i<nums.length;i++){
            max = Math.max(max,nums[i]);
            p += nums[i] + max ;
            res[i] = p;
        }return res;
    }
}