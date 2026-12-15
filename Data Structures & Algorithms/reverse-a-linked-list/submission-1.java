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
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return head;
        }
        ListNode last=head;
        ListNode next=null;
        ListNode previous=null;
        
        while(last!=null){
            next=last.next;
            last.next=previous;
            previous=last;
            last=next;
        }
        return previous;
    }
}
