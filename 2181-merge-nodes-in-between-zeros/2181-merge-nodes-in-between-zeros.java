/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode result=head;
        ListNode curr=head.next;
        int sum=0;
        while(curr!=null){
            if(curr.val==0){
                result=result.next;
                result.val=sum;
                sum=0;
            }
            else{
                sum+=curr.val;
            }
            curr=curr.next;
        }
        result.next=null;
        return head.next;
    }
}