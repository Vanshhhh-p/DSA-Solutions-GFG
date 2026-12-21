# Intersection in Y Shaped Lists

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the heads of two non-empty singly linked lists, **head1** and **head2**, return the node where the two linked lists intersect. If the two lists do not intersect, return null.

 **Note:** The custom input contains a non-empty singly linked list common. Initially, head1 and head2 do not share any node. The last node of each list is then connected to the head of common, creating an intersection at the first node of common. If common is empty, the two lists do not intersect at all.

 **Examples:** 

```
Input: head1 = 10 -> 15 -> 30, head2 = 3 -> 6 -> 9 -> 15 -> 30
Output: 15
Explanation: From the image, it is clear that the common part is 15 -> 30, and its starting node is 15.

``` ```
Input: head1 = 4 -> 1 -> 8 -> 5, head2 = 5 -> 6 -> 1 -> 8 -> 5
Output: 1
Explanation: From the image, it is clear that the common part is 1 -> 8 -> 5, and its starting node is 1.

```

## Solution

**Language:** Java  
**Runtime:** 0.35 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:39:36.578Z  

```java
/* Structure of a Linked List node
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        if (head1 == null || head2 == null) return null;

                Node a = head1;
                Node b = head2;

                while (a != null && b != null) {
                    a = a.next;
                    b = b.next;
                }

                if (a == null) {
                    // Either b's length is bigger or equal to a
                    int bExtraLength = 0;
                    while (b != null) {
                        bExtraLength++;
                        b = b.next;
                    }
                    while (bExtraLength-- > 0) head2 = head2.next;
                }
                else {
                    // Either a's length is bigger or equal to b
                    int aExtraLength = 0;
                    while (a != null) {
                        aExtraLength++;
                        a = a.next;
                    }
                    while (aExtraLength-- > 0) head1 = head1.next;
                }

                while (head1 != null && head2 != null) {
                    if (head1 == head2) {
                        return head1;
                    }
                    else {
                        head1 = head1.next;
                        head2 = head2.next;
                    }
                }
                return null;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/intersection-point-in-y-shapped-linked-lists/1)