class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] arr = new int[n];
        long sum = 0;
        int avg = 0;
        Arrays.fill(arr,-1);
        
        int val = 2 * k + 1;
        if(n < val){
            return arr;
        }
        for(int i =0;i<val;i++){
            sum += nums[i];
        }
        avg = (int) (sum/val);
        
        for(int i =k;i<n-k-1;i++){
            arr[i] = avg;
            sum = sum - nums[i-k] + nums[i+k+1];
            avg = (int) (sum/val);
        }
        arr[n-k-1] = avg;
        return arr;
    }
}