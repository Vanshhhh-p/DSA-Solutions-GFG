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
