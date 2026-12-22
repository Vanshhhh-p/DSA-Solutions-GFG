# Binary to Decimal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **b** representing a binary number, return its decimal equivalent as an integer.

 **Examples:** 

```
Input: b = "111"
Output: 7
Explanation: The decimal equivalent of the binary number 111 is 22 + 21 + 20 = 7.
``` ```
Input: b = "1010"
Output: 10
Explanation: The decimal equivalent of the binary number 1010 is 23 + 21 = 10.
``` ```
Input: b = "100001"
Output: 33
Explanation: The decimal equivalent of the binary number 100001 is 25 + 20 = 33.
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T09:58:27.041Z  

```java
class Solution {
    public int binaryToDecimal(String b) {
        int decimal = 0;
        int power = 0;
        for (int i = b.length() - 1; i >= 0; i--) {
                    int bit = b.charAt(i) - '0';

                    decimal += bit * Math.pow(2, power);
                    power++;
                }
        return decimal;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/binary-number-to-decimal-number3525/1)