class Solution {
    public ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode curr = head.next;
        ListNode next = curr.next;

        curr.next = head;
        head.next = swapPairs(next);

        return curr;
    }
}