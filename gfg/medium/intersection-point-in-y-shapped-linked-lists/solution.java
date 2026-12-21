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