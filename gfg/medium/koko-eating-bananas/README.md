# Koko Eating Bananas

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Koko is given an array **arr[],** where each element represents a pile of bananas. She has exactly **k**  hours to eat all the bananas.

Each hour, Koko can choose one pile and eat up to **s** bananas from it.

- If the pile has **at least** **s** bananas, she eats exactly **s** bananas.
- If the pile has fewer than **s** bananas, she eats the entire pile in that hour.

Koko can only eat from one pile per hour.

Your task is to find the minimum value of **s** (bananas per hour) such that Koko can finish all the piles within **k** hours.

 **Examples:** 

```
Input: arr[] = [5, 10, 3], k = 4
Output: 5
Explanation: If Koko eats at the rate of 5 bananas per hour:
First pile of 5 bananas will be finished in 1 hour.
Second pile of 10 bananas will be finished in 2 hours.
Third pile of 3 bananas will be finished in 1 hours.
Therefore, Koko can finish all piles of bananas in 1 + 2 + 1 = 4 hours.
``` ```
Input: arr[] = [5, 10, 15, 20], k = 7
Output: 10
Explanation: If Koko eats at the rate of 10 bananas per hour, it will take 6 hours to finish all the piles.
```

## Solution

**Language:** Java  
**Runtime:** 0.77 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T14:10:25.244Z  

```java
class Solution {
    static boolean itCanEat (int[] arr, int h , int speed) {
        int hours = 0;
        for (int i : arr) {
            hours += (int) Math.ceil((double) i / speed);
        }
        return hours <= h;
    }
    public int kokoEat(int[] arr, int k) {
        int minSpeed = 1;
        int maxSpeed = Integer.MIN_VALUE;
        
        for (int i : arr) {
            maxSpeed = Math.max(maxSpeed , i);
        }
        
        while (minSpeed < maxSpeed) {
            int mid = minSpeed + (maxSpeed - minSpeed) / 2;
            if (itCanEat (arr , k , mid)) {
                maxSpeed = mid;
            }
            else minSpeed = mid + 1;
        }
        return minSpeed;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/koko-eating-bananas/1)