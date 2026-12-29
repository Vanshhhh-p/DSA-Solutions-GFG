# Split Array Largest Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an array **arr[]** and an integer **k**, divide the array into **k** contiguous subarrays such that the **maximum** sum among these subarrays is **minimized**. Find this minimum possible **maximum sum**.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4], k = 3
Output: 4
Explanation: Optimal Split is [1, 2], [3], [4]. Maximum sum of all subarrays is 4, which is minimum possible for 3 splits.

``` ```
Input: arr[] = [1, 1, 2], k = 2
Output: 2
Explanation: Splitting the array as [1, 1] and [2] is optimal. This results in a maximum sum subarray of 2.
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:58:25.004Z  

```java
class Solution {
    static int numberOfSubArrayWithMaximumSum (int[] arr , int mid) {
        int count = 1;
        int sum = 0;
        
        for (int i : arr) {
            if (sum + i > mid) {
                sum = i;
                count++;
            }
            else sum += i;
        }
        return count;
    }
    public int splitArray(int[] arr, int k) {
        int low = 0;
        int high = 0;
        for (int i : arr) {
            high += i;
            low = Math.max(low , i);
        }
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            int n = numberOfSubArrayWithMaximumSum (arr , mid);
            if (n > k) {
                low = mid + 1;
            }
            else {
                high = mid;
            }
        }
        return low;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-array-largest-sum--141634/1)