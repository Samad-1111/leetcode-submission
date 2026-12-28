class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {

        long sum2 = 0;
        List<Integer> li = new ArrayList<>();
        
        for(int i =0;i<nums.length;i++){
            int sum = 0;
            for(int j = i;j<nums.length;j++){
                sum += nums[j];
                li.add(sum);
            }
        }
        Collections.sort(li);
        for(int i =left - 1;i< right;i++){
            sum2 += (li.get(i));
        }
        return (int) (sum2 % 1000000007);
    }
}