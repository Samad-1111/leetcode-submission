class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int n1 = t.length();
        int n2 = s.length();
        int l = 0 , min = Integer.MAX_VALUE;
        int minStart = 0, count = n1;

        for(int i = 0;i<n1;i++){
            char ch1 = t.charAt(i);
            hm.put(ch1,hm.getOrDefault(ch1,0)+1);
        }
        for(int r = 0;r<n2;r++){
            char ch2 = s.charAt(r);
            if(hm.containsKey(ch2)){
                if(hm.get(ch2) > 0){
                    count--;
                }
                    hm.put(ch2, hm.get(ch2) - 1);
            }
            while(count == 0){
                if(r-l+1 < min){
                    min = r-l+1;
                    minStart = l;
                }
                if(hm.containsKey(s.charAt(l))){
                    hm.put(s.charAt(l), hm.get(s.charAt(l)) + 1);
                    if(hm.get(s.charAt(l)) > 0){
                        count++;
                    }
                }
                l++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(minStart,min+minStart);
    }
}