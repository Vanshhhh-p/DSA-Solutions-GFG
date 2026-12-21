/* Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    static Node getMiddle (Node head) {
        
        Node slow = head;
        Node fast = head;
        
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        
        return slow;
    }
    public Node deleteMid(Node head) {
        if (head == null || head.next == null) return null;
        Node mid = getMiddle (head);
        Node temp = head;
        
        while (temp.next != mid) temp = temp.next;
        
        temp.next = temp.next.next;
        return head;
    }
}