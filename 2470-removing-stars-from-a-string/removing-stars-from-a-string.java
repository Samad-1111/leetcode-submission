class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '*') {
                st.pop();
            } else {
                st.push(s.charAt(i));
            }
        }
        
        StringBuilder sb = new StringBuilder();
        int n2 = st.size();
        for (int i = 0; i < n2; i++) {
            sb.append(st.pop());
        }
        
        return sb.reverse().toString();
    }
}
