# Smallest Divisor

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **`arr[]`** and an integer **`k`** (where `k ≥ arr.length`), find the **smallest** positive integer divisor such that the sum of the **ceiling** values of each element in ` **arr[]** ` divided by this divisor is less than or equal to `k.`

 **Examples:** 

```
Input: arr[] = [1, 2, 5, 9], k = 6
Output: 5
Explanation: 5 is the smallest divisor having sum of quotients (1 + 1 + 1 + 2 = 5) less than or equal to 6.

``` ```
Input: arr[] = [1, 1, 1, 1], k = 4
Output: 1
Explanation: 1 is the smallest divisor having sum of quotients (1 + 1 + 1 + 1 = 4) less than or equal to 4.
```

## Solution

**Language:** Java  
**Runtime:** 0.43 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:13:40.152Z  

```java
class Solution {
    static int checkSumOfResultOfMid(int[] nums, int divisor) {
            int sum = 0;

            for (int i : nums) {
                sum += (i + divisor - 1) / divisor;
            }

            return sum;
    }
    int smallestDivisor(int[] arr, int k) {
        int low = 1;
                int high = 0;
                for (int i : arr) {
                    high = Math.max (high , i);
                }

                while (low < high) {
                    int mid = low + (high - low) / 2;
                    int n = checkSumOfResultOfMid (arr , mid);
                    if (n > k) low = mid + 1;
                    else high = mid;
                }
                return low;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-divisor/1)