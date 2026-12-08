class Solution {
    public Node insertPos(Node head, int pos, int val) {
        Node newNode = new Node(val);

        // Insert at first position
        if (pos == 1) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;

        // Reach previous node
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            return head;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }
}