class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();

        int c = 0;
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
                c++;
            }
            else if(ch == '(') {
                st.push('(');
                c++;
            }

            else if(!st.isEmpty() && st.peek() == ')'){
                c++;
            }
            else if(!st.isEmpty() && ch == ')'){
                st.pop();
                c--;
            }
    }
    return c;
    }
}