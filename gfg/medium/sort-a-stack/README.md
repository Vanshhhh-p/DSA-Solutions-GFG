# Sort Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a stack of integers  **st[]**. Sort the stack in ascending order (smallest element at the bottom and largest at the top).

 **Examples:** 

```
Input: st[] = [41, 3, 32, 2, 11]
Output: [41, 32, 11, 3, 2]
Explanation: After sorting, the smallest element (2) is at the bottom and the largest element (41) is at the top.

```

```
Input: st[] = [3, 2, 1]
Output: [3, 2, 1]
Explanation: The stack is already sorted in ascending order.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T16:19:49.289Z  

```java
class Solution {
    public void sortStack(Stack<Integer> st) {
        ArrayList<Integer> arr = new ArrayList<>();

        while (!st.isEmpty()) {
            arr.add(st.pop());
        }

        Collections.sort(arr);

        for (int i = 0; i < arr.size(); i++) {
            st.push(arr.get(i));
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-a-stack/1)