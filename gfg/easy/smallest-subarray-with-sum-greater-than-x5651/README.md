# Smallest Subarray Sum Greater Than x

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **x** and an array of integers, **arr[]**. Find the length of the smallest subarray whose sum is strictly greater than **x**.

If no such subarray exists, return **0**.

 **Examples:** 

```
Input: x = 51, arr[] = [1, 4, 45, 6, 0, 19]
Output: 3
Explanation: The smallest subarray with a sum greater than 51 is [4, 45, 6], whose sum is 55 and length is 3.
``` ```
Input: x = 100, arr[] = [1, 10, 5, 2, 7]
Output: 0
Explanation: No subarray has a sum greater than 100. Hence, the answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T16:40:11.544Z  

```java
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int minWindow = Integer.MAX_VALUE;
        int currSum = 0;
        
        int i = 0;
        int j = 0;
        
        while (j < arr.length) {
            currSum += arr[j];
            j++;
            
            while (currSum > x) {
                int currWindow = j - i;
                minWindow = Math.min(currWindow , minWindow);
                
                currSum -= arr[i];
                i++;
            }
        }
        
        return minWindow == Integer.MAX_VALUE ? 0 : minWindow;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1)