class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int c = 0,sum =0;
        double avg;
        for(int i = 0;i<k;i++){
            sum += arr[i];
        }
        avg = sum/k;
        if(avg >= threshold) c++;

        for(int i = k;i<arr.length;i++){
            sum = sum - arr[i-k] + arr[i];
            avg = sum/k;                // we can also check sum >= threshold * k.
            if(avg >= threshold) c++;   //avg ---> sum/k >= threshold -->> sum >= threshold * k.
        }
        return c;
    }
}