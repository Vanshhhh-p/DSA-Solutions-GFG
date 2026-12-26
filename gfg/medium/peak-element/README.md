# Peak in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** where no two adjacent elements are same, find the index of a peak element. An element is considered to be a peak if it is greater than its adjacent elements (if they exist).

If there are multiple peak elements, Return index of any one of them.

 **Note:** Consider the element before the first element and the element after the last element to be negative infinity.

 **Examples :** 

```
Input: arr = [1, 2, 4, 5, 7, 8, 3]
Output: 5
Explanation: arr[5] = 8 is a peak element because arr[4] < arr[5] > arr[6].
``` ```
Input: arr = [10, 20, 15, 2, 23, 90, 80]
Output: 5
Explanation: Elements 20 at index 1 and 90 at index 5 are both peak elements since 10 < 20 > 15 and 23 < 90 > 80, respectively. Either of these indices is accepted as a valid answer.
```

## Solution

**Language:** Java  
**Runtime:** 0.41 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T07:00:45.935Z  

```java
class Solution {
    public int peakElement(int[] arr) {
        int s = 0;
        int e = arr.length - 1;
        
        while (s < e) {
            int mid = s + (e - s) / 2;
            
            if (arr[mid] > arr[mid + 1]) e = mid;
            else s = mid + 1;
        }
        return s;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/peak-element/1)