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