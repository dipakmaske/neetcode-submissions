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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode first=head;
        while(n>0){
            first=first.next;
            n--;
        }
        ListNode dummy=new ListNode(-1);
        ListNode second=dummy;
        second.next=head;
        while(first!=null){
            first=first.next;
            second=second.next;
        }
        ListNode nodeToDelete=second.next;
        second.next=nodeToDelete.next;
        return dummy.next;

    }
}
