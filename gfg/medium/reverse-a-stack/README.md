# Reverse a Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a stack  **st[]**, reverse the order of its elements. The input array represents the stack from bottom to top, where the last element is the top. Print the reversed stack from bottom to top.

 **Examples:** 

```
Input: st[] = [1, 2, 3, 4]
Output: [4, 3, 2, 1]
Explanation: After reversing, the old top is at the bottom and the old bottom is the new top.

```

```
Input: st[] = [3, 2, 1]
Output: [1, 2, 3]
Explanation: After reversing, the old top is at the bottom and the old bottom is the new top.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T16:48:36.294Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-stack/1)