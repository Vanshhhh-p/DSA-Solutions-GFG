import java.util.*;

class Solution {
    public int longestSubarray(int[] arr) {
        int n = arr.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        // Nearest greater element on left
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Nearest greater element on right
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            int len = right[i] - left[i] - 1;

            if (arr[i] <= len) {
                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}