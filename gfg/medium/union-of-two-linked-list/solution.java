class Solution {
    public Node makeUnion(Node head1, Node head2) {
        HashSet<Integer> set = new HashSet<>();

        Node dummy = new Node(-1);
        Node tail = dummy;

        Node temp = head1;

        while (temp != null) {
            if (set.add(temp.data)) {
                tail.next = new Node(temp.data);
                tail = tail.next;
            }
            temp = temp.next;
        }

        temp = head2;

        while (temp != null) {
            if (set.add(temp.data)) {
                tail.next = new Node(temp.data);
                tail = tail.next;
            }
            temp = temp.next;
        }

        return dummy.next;
    }
}