class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character,Integer> hm = new HashMap<>();

        int l = 0,n1 = s1.length(),n2 = s2.length();
        int k = n1;

        for(int r =0;r<n1;r++){
            char ch1 = s1.charAt(r);
            hm.put(ch1,hm.getOrDefault(ch1,0)+1);
        }
        for(int r =0;r<n2;r++){
            char ch2 = s2.charAt(r);
            hm.put(ch2,hm.getOrDefault(ch2,0)-1);
            
            while(r - l + 1 > k){
                hm.put(s2.charAt(l), hm.getOrDefault(s2.charAt(l),0)+1);
                l++;
            }
            
            if(r - l + 1 == k){
                boolean match = true;
                for(int i = 0;i<k;i++){
                    if(hm.get(s1.charAt(i)) != 0){
                        match = false;
                        break;
                        }
                    }
                      if(match) return true;
                }
        }return false;
    }
}
