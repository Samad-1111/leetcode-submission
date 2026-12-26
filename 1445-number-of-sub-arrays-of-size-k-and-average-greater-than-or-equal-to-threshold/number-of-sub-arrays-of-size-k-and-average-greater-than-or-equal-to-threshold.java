class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count = 0;
        double max = Integer.MIN_VALUE;
        double sum =0;
        double avg = 0;

        for(int i =0;i<k;i++){
            sum += arr[i];
        }
            avg = sum / k;
            if(avg >= threshold) count++;

        for(int i = k;i<arr.length;i++){
            sum = sum - arr[i-k] + arr[i];
            avg = sum / k;
            if(avg >= threshold) count++;
        }return count;
    }
}