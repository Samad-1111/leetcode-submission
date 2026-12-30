class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
    
        for (int i = 0; i < s.length(); i++) {
            // small to caps -32 and caps to small +32
            if (st.size() > 0 && 
               ((s.charAt(i) >= 'A' && s.charAt(i) <= 'Z' && s.charAt(i) + 32 == st.peek()) ||
                (s.charAt(i) >= 'a' && s.charAt(i) <= 'z' && s.charAt(i) - 32 == st.peek()))) {
                st.pop();
                continue;
            }
            st.push(s.charAt(i));
        }

        StringBuilder sb = new StringBuilder();
        int n2 = st.size();
        for (int i = 0; i < n2; i++) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
