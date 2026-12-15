class Solution {
    public boolean checkRedundancy(String s) {
        Deque<Character> st = new ArrayDeque<>();
        
        for (char ch : s.toCharArray()) {
            
            // if ch is opening bracket or operator push it into stack 
            if (ch == '(') {
                st.push(ch);
            }
            else if (ch == '+' || ch == '-' || ch == '/' || ch == '*') {
                st.push(ch);
            }
            else if (ch == ')') {
                // pop until relevant opening bracket not found for the closing brackets
                boolean operator = false;
                while (!st.isEmpty()) {
                    char temp = st.peek();
                    if (temp == '+' || temp == '-' || temp == '/' || temp == '*') {
                        operator = true;
                    }
                    
                    if (ch == ')' && temp == '(') {
                        st.pop();
                        break;
                    }
                    st.pop();
                }
                
                if (!operator) return true;
            }
        }
        // redundant brackets not found
        return false;
    }
}
