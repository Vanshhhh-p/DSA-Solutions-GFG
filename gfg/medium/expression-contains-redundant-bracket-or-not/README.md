# Check Redundant Brackets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string of balanced expression  **s**, check if it contains a redundant parenthesis or not. A set of parenthesis are redundant if the same sub-expression is surrounded by unnecessary or multiple brackets.
 **Note:**  Expression may contain  **+, -, *,**  and **/**  operators. Given expression is  **valid**  and there are  **no white**  spaces present.

 **Examples:** 

```
Input: s = "((a+b))"
Output: true 
Explanation: ((a+b)) can reduced to (a+b).
```

```
Input: s = "(a+(b)/c)"
Output: true
Explanation: (a+(b)/c) can reduced to (a+b/c) because b is surrounded by () which is redundant.

```

```
Input: s = "(a+b+(c+d))"
Output: false
Explanation:(a+b+(c+d)) doesn't have any redundant or multiple brackets.
```

**Constraints:
**1 ≤ |s| ≤105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T17:48:00.498Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/expression-contains-redundant-bracket-or-not/1)