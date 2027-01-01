class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        
        // negative value <----
        // positive value ---->
        //collision : 1, smaller values disappers.
        //            2, same value both values destroys.

        Stack<Integer> st = new Stack<>();
        int n = asteroids.length;
        
        for(int i =0;i<n;i++){
            if(asteroids[i] < 0){
                if(!(st.isEmpty()) && st.peek() < 0){
                    st.push(asteroids[i]);
                    continue;
                }
                int pos = -1 *  asteroids[i] ;
                while(!(st.isEmpty()) && st.peek() < pos && st.peek() > 0){
                    st.pop();
                }
                if(!(st.isEmpty()) && st.peek() == pos){
                    st.pop();
                    continue;
                }
                if(!(st.isEmpty()) && st.peek() > pos){
                    continue;
                }
            }
            st.push(asteroids[i]);
        }
        int[] arr = new int[st.size()] ;
        for(int i = st.size()-1;i>=0;i--){
            arr[i] = st.pop();
        }
        return arr;
    }
}