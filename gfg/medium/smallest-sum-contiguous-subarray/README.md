# Minimum Sum Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]**, find the minimum sum of a subarray containing atleast one element in the given array.

 **Examples:** 

```
Input: arr[] = [3, -4, 2, -3, -1, 7, -5]
Output: -6
Explanation: The subarray [-4, 2, -3, -1] has the minimum sum, which is -6.
``` ```
Input: arr[] = [4, -6, 3, -2, 5, -8, 2]
Output: -8
Explanation: The subarray [-8] has the minimum sum, which is -8.
``` ```
Input: arr[] = [2, 6, 8, 1, 4]
Output: 1
Explanation: The subarray [1] has the minimum sum, which is 1.
```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T16:35:04.805Z  

```java

class Solution {
    public int minSubarraySum(int[] arr) {

        int minSum = arr[0];
        int currSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currSum = Math.min(arr[i], currSum + arr[i]);

            minSum = Math.min(minSum, currSum);
        }

        return minSum;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-sum-contiguous-subarray/1)