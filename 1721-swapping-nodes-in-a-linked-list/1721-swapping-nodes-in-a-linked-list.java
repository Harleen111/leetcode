class Solution {
    public ListNode swapNodes(ListNode head, int k) {

        // Find first node
        ListNode first = head;
        ListNode prev1 = null;

        for (int i = 1; i < k; i++) {
            prev1 = first;
            first = first.next;
        }

        // Find second node
        ListNode second = head;
        ListNode prev2 = null;
        ListNode temp = first;

        while (temp.next != null) {
            prev2 = second;
            second = second.next;
            temp = temp.next;
        }

        // If first and second are same
        if (first == second) {
            return head;
        }

        // Handle first node being head
        if (prev1 == null) {
            head = second;
        } else {
            prev1.next = second;
        }

        // Handle second node being head
        if (prev2 == null) {
            head = first;
        } else {
            prev2.next = first;
        }

        // Swap next pointers
        ListNode next1 = first.next;
        first.next = second.next;
        second.next = next1;

        return head;
    }
}