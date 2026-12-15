class Solution {
    static void insertAtBottom (Stack<Integer> st, int value) {
        // Base case 
        if (st.empty()) {
            st.push(value);
            return;
        }
        
        int topValue = st.peek();
        st.pop();
        insertAtBottom (st, value);
        st.push(topValue);
        
    }
    public void reverseStack(Stack<Integer> st) {
        // Base case 
        if (st.empty()) {
            return;
        }
        
        int topValue = st.peek();
        st.pop();
        reverseStack(st);
        insertAtBottom(st, topValue);
    }
}