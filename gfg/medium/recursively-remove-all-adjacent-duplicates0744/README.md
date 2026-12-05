# Recursively Remove All Adjacent Duplicates

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string s, remove all its adjacent duplicate characters recursively, until there are no adjacent duplicate characters left.

 **Note:**  If the resultant string becomes empty, return an empty string.

 **Examples:** 

```
Input: s = "geeksforgeek"
Output: "gksforgk"
Explanation:  g(ee)ksforg(ee)k -> gksforgk
```

```
Input: s = "abccbccba"
Output: ""
Explanation: ab(cc)b(cc)ba->abbba->a(bbb)a->aa->(aa)->""(empty string)

```

```
Input: s = "abcd"
Output: "abcd"
Explanation: There are no adjacent duplicate characters
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T17:21:33.816Z  

```java

class Solution {
    public String removeUtil(String s) {

        StringBuilder sb = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            int j = i;

            while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                j++;
            }

            if (j - i == 1) {
                sb.append(s.charAt(i));
            }

            i = j;
        }

        String result = sb.toString();

        if (result.length() == s.length()) {
            return result;
        }

        return removeUtil(result);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/recursively-remove-all-adjacent-duplicates0744/1)