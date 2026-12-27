# Longest Subarray Length

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers **arr[],** find the length of the longest subarray such that all the elements of the subarray are smaller than or equal to the length of the subarray. 

 **Examples:** 

```
Input: arr[] = [1, 2, 3]
Output: 3
Explanation: The longest subarray is the entire array itself, which has a length of 3. All elements in the subarray are less than or equal to 3.
``` ```
Input: arr[] = [6, 4, 2, 5]
Output: 0
Explanation: There is no subarray where all elements are less than or equal to the length of the subarray. The longest subarray is empty, which has a length of 0.
```

## Solution

**Language:** Java  
**Runtime:** 0.39 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T16:44:37.493Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-subarray-length--202010/1)