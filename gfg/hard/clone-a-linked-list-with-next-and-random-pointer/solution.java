/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        data = x;
        next = null;
        random = null;
    }
}*/

class Solution {
    public Node cloneLinkedList(Node head) {
                if (head == null) {
                    return null;
                }

                // Step 1 : Clone nodes add
                Node temp = head;
                while (temp != null) {
                    Node cloneNode = new Node (temp.data);
                    cloneNode.next = temp.next;
                    temp.next = cloneNode;
                    temp = cloneNode.next;
                }

                // Step 2 : copy random pointers
                temp = head;
                while (temp != null) {
                    Node oldNode = temp;
                    Node newNode = temp.next;

                    // observation -> newNode ka random = oldNode ka random ka random ka next
                    if (oldNode.random != null) {
                        newNode.random = oldNode.random.next;
                    } 
                    temp = newNode.next;
                }

                    // Step 3 : detach this list
                    temp = head;
                    Node ansListHead = head.next;


                    while (temp != null) {
                        Node oldNode = temp;
                        Node cloneNode = temp.next;

                        // detach Logic
                        oldNode.next = cloneNode.next;
                        if (cloneNode.next != null) {
                            cloneNode.next = cloneNode.next.next;
                        }

                        temp = temp.next;
                    }

                    return ansListHead;
            }
}