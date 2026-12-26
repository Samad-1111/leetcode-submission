class Solution {
    public int maxVowels(String s, int k) {
        int max = Integer.MIN_VALUE;
        int c = 0;
        char ch,ch2;

        for(int i = 0;i < k; i++){
            ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch =='o' || ch =='u'){
                c++;
            }
            max = Math.max(max,c);
        }
        for(int i = k; i < s.length();i++){
            ch = s.charAt(i-k);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch =='o' || ch =='u'){
                c--;
            }
            ch2 = s.charAt(i);
            if(ch2 == 'a' || ch2 == 'e' || ch2 == 'i' || ch2 =='o' || ch2 =='u'){
                c++;
            }
            max = Math.max(max,c);
        }return max;
    }
}