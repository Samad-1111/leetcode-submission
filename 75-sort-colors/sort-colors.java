class Solution {
    public void sortColors(int[] nums) {

        int c = 0;
        int[] arr = new int[3];
        for(int i =0;i<nums.length;i++){
            arr[nums[i]]++;               //counts occurence of the nums.
        }
        for(int i=0;i<arr.length;i++){
            for(int j =0;j<arr[i];j++){
                nums[c++] = i;
            }
        }
        System.out.println(nums);
    }
}

