class Solution {
    static void helper (Stack<Integer> st , int value) {
        // Base case 
        if (st.empty()) {
            // we have to insert value -> x
            st.push(value);
            return;
        }
        
        int topValue = st.peek();
        st.pop();
        // Recursion call
        helper(st , value);
        st.push(topValue);
        
    }
    public Stack<Integer> insertAtBottom(Stack<Integer> st, int x) {
        
        int value = x;
        helper(st , value);
        return st;
    }
}