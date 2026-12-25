# Longest Subarray with Atmost 2 Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** consisting of positive integers, your task is to find the length of the longest subarray that contains at most two distinct integers.

 **Examples:** 

```
Input: arr[] = [2, 1, 2]
Output: 3
Explanation: The entire array [2, 1, 2] contains at most two distinct integers (2 and 1). Hence, the length of the longest subarray is 3.
``` ```
Input: arr[] = [3, 1, 2, 2, 2, 2]
Output: 5
Explanation: The longest subarray containing at most two distinct integers is [1, 2, 2, 2, 2], which has a length of 5.
```

## Solution

**Language:** Java  
**Runtime:** 1.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T14:31:42.408Z  

```java
class Solution {
    public int totalElements(int[] arr) {
        Map <Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int maxSubarray = 0;
        
        for (int right = 0; right < arr.length; right++) {
            int currCount = basket.getOrDefault(arr[right] , 0);
            basket.put(arr[right] , currCount + 1);
            
            while (basket.size() > 2) {
                int numCount = basket.get(arr[left]);
                if (numCount == 1) basket.remove(arr[left]);
                else basket.put(arr[left] , numCount - 1);
                
                left++;
            }
            maxSubarray = Math.max(maxSubarray , right - left + 1);
        }
        return maxSubarray;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-subarray-with-atmost-two-distinct-integers/1)