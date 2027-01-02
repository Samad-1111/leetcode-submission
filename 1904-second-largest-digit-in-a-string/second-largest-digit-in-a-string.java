class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int smax = -1;

        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                if(ch - '0'> max){
                    smax = max;
                    max = ch -'0';
                }
                if(ch - '0' > smax && ch - '0' < max){
                    smax = ch - '0';
                }
            }
        }
        return smax;
    }
}