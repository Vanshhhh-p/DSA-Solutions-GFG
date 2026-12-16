# Insert in Sorted List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a linked list sorted in ascending order and an integer called  **key**, insert data in the linked list such that the list remains sorted.

 **Examples:** 

```
Input: list[] = [25, 36, 47, 58, 69, 80], key = 19

Output: [19, 25, 36, 47, 58, 69, 80]

Explanation: After inserting 19 the sorted linked list will look like the one in the output.
```

```
Input: list[] = [50, 100], key = 75

Output: [50, 75, 100]

Explanation: After inserting 75 the sorted linked list will look like the one in the output.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:20:25.525Z  

```java
/* Definition of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class Solution {
    public Node sortedInsert(Node head, int key) {
        Node newNode = new Node (key);
        if (head.data > key) {
            newNode.next = head;
            head = newNode;
            return head;
        }
        Node prev = head;
        Node curr = head.next;
        
        while (curr != null) {
            
            
            if (curr.data > key) {
                newNode.next = curr;
                prev.next = newNode;
                return head;
            }
            curr = curr.next;
            prev = prev.next;
            
            if (curr == null) {
                prev.next = newNode;
                return head;
            }
        }
        return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insert-in-a-sorted-list/1)