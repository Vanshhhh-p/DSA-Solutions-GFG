# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

``` ```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

``` ```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:32:50.938Z  

```java
class Solution {
    public int longestUniqueSubstr(String s) {
        HashSet<Character> st = new HashSet<>();
        int left = 0;
        int max = 0;
        
        for (int i = 0; i < s.length(); i++) {
            while (st.contains(s.charAt(i))) {
                st.remove(s.charAt(left));
                left++;
            }
            
            st.add(s.charAt(i));
            max = Math.max(max , i - left + 1);
        }
        
        return max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)