class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0,len=0;
        int l =0,n =s.length();

        for(int r = 0;r<n;r++){
            for(int k = l ;k<r;k++){
                if(s.charAt(k) == s.charAt(r)){
                    l = k + 1;
                    break;
                }
            }len = r - l + 1;
            max = Math.max(max,len);
        }
        return max;
    }
}