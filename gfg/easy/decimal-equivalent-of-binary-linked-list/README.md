# Decimal Equivalent of Binary Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a singly linked list where each node contains either 0 or 1. The linked list represents a binary number, where the head node is the most significant bit (MSB). 

Convert this binary number into its **decimal** equivalent. If the linked list is empty, it represents the number 0.

Since the result can be very large, return the answer modulo **109+7.** 

 **Examples:** 

```
Input: LinkedList: 1 -> 1 -> 1 -> 0
    
Output: 14
Explanation: 1 *23 + 1* 22 + 1 *21 + 0* 20 =  8 + 4 + 2 + 0 = 14
``` ```
Input: LinkedList: 0 -> 1 -> 1
     
Output: 3
Explanation: 0 *22 + 1* 21 + 1*20 =  1 + 2 + 0 = 3
```

 **Constraints:** 0 ≤ size of LinkedLists ≤ 106 Data of each node is either 0 or 1

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T10:05:03.484Z  

```java
class Solution {
    public int decimalValue(Node head) {
        long dec = 0;

        Node temp = head;

        while (temp != null) {
            dec = dec * 2 + temp.data;
            dec = dec % 1000000007;
            temp = temp.next;
        }

        return (int) dec;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/decimal-equivalent-of-binary-linked-list/1)