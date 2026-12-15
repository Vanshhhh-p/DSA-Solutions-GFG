# Reverse Equation

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a mathematical equation represented by a string  **s**  that contains only digits (0-9) and the operators +, -, *, and /, reverse the entire equation such that the order of the numbers and operators is reversed, but the internal digits of each individual number remain in their original order.

 **Examples:** 

```
Input: s = "20-3+5*2"
Output: 2*5+3-20
Explanation: The equation is reversed with numbers remaining the same.

```

```
Input: s = "5+2*56-2/4"
Output: 4/2-56*2+5
Explanation: The equation is reversed with numbers remaining the same.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T17:59:24.430Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reversing-the-equation2205/1)