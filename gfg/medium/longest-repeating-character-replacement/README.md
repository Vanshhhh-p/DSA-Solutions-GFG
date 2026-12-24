# Longest Repeating Character Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string **s** of length **n**  consisting of uppercase English letters and an integer **k**, you are allowed to perform **at most** k operations.  In each operation, you can change any character of the string to any other uppercase English letter.

Determine the length of the longest substring that can be transformed into a string with all identical characters after performing at most k such operations.

 **Examples:** 

```
Input: s = "ABBA", k = 2 
Output: 4 
Explanation: The string "ABBA" can be fully converted into the same character using at most 2 changes. By replacing both 'A' with 'B', it becomes "BBBB". Hence, the maximum length is 4.

``` ```
Input: s = "ADBD", k = 1
Output: 3
Explanation: In the string "ADBD", we can make at most 1 change. By changing 'B' to 'D', the string becomes "ADDD", which contains a substring "DDD" of length 3.
```

 **Constraints:** 1 ≤ n, k ≤ 105 s consists of only uppercase English letters.

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T17:19:15.992Z  

```java
class Solution {
    public int longestSubstr(String s, int k) {
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxWindowSize = 0;
        
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right)- 'A']++;
            
            maxFreq = Math.max (maxFreq , freq[s.charAt(right)- 'A']);
            
            int windowLength = right - left + 1;
            if (windowLength - maxFreq > k) {
                freq[s.charAt(left)- 'A']--;
                left++;
            }
            windowLength = right - left + 1;;
            maxWindowSize = Math.max(windowLength ,maxWindowSize );
        }
        return maxWindowSize;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-repeating-character-replacement/1)