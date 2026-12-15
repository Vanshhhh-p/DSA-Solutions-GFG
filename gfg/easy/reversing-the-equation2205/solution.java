class Solution {
    String reverseEqn(String s) {

        Stack<String> st = new Stack<>();

        StringBuilder num = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                num.append(ch);
            }
            else {
                if (num.length() > 0) {
                    st.push(num.toString());
                    num.setLength(0);
                }

                st.push(String.valueOf(ch));
            }
        }

        if (num.length() > 0) {
            st.push(num.toString());
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.toString();
    }
}