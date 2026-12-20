# Delete Nodes with Greater on Right

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a singly linked list, remove all nodes that have a node with a greater value anywhere to their right in the list. Return the head of the modified linked list.

 **Examples:** 

```
Input: LinkedList = 12->15->10->11->5->6->2->3
Output: 15->11->6->3

Explanation: Since, 12, 10, 5 and 2 are the elements which have greater elements on the following nodes. So, after deleting them, the linked list would like be 15, 11, 6, 3.

``` ```
Input: LinkedList = 10->20->30->40->50->60
Output: 60

Explanation: All the nodes except the last node has a greater value node on its right, so all the nodes except the last node must be removed.
```

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T17:02:07.192Z  

```java
class Solution {

    Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    Node compute(Node head) {

        head = reverse(head);

        int max = head.data;
        Node curr = head;

        while (curr != null && curr.next != null) {

            if (curr.next.data < max) {
                curr.next = curr.next.next;
            }
            else {
                curr = curr.next;
                max = curr.data;
            }
        }

        return reverse(head);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-nodes-having-greater-value-on-right/1)