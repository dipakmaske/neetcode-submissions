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
    public boolean hasCycle(ListNode head) {
        ListNode temp=head;
        HashSet<ListNode>hs=new HashSet<>();
        while(temp!=null){
            if(hs.contains(temp)){
                return true;
            }
            hs.add(temp);
            temp=temp.next;
        }
        return false;
    }
}
