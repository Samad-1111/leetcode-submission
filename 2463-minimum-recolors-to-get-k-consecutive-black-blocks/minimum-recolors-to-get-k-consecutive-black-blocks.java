class Solution {
    public int minimumRecolors(String blocks, int k) {
        int c = 0;
        int min = Integer.MAX_VALUE;
        for(int i =0;i<k;i++){
            if(blocks.charAt(i)  != 'B'){
                c++;
            }
        }min = c;
        
        for(int i = k;i<blocks.length();i++){
            if(blocks.charAt(i) != 'B'){
                c++;
            }
            if(blocks.charAt(i-k) != 'B'){
                c--;
            }
            min = Math.min(min,c);
        }
        return min;
    }
}