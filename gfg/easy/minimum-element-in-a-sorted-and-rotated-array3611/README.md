# Sorted and Rotated Minimum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A sorted array of distinct elements **arr[]**  is rotated at some unknown point, the task is to find the minimum element in it. 

 **Examples:** 

```
Input: arr[] = [5, 6, 1, 2, 3, 4]
Output: 1
Explanation: 1 is the minimum element in the array.
``` ```
Input: arr[] = [3, 1, 2]
Output: 1
Explanation: Here 1 is the minimum element.

``` ```
Input: arr[] = [4, 2, 3]
Output: 2
Explanation: Here 2 is the minimum element.
```

## Solution

**Language:** Java  
**Runtime:** 1.59 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T17:24:18.731Z  

```java
class Solution {
    public int findMin(int[] arr) {
        int s = 0;
        int e = arr.length - 1;

        while (s < e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] > arr[e]) {
                s = mid + 1;
            } else {
                e = mid;
            }
        }

        return arr[s];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-element-in-a-sorted-and-rotated-array3611/1)