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
        // Empty List or single node list
        if (head==null || head.next==null) {
            return head;
        }

        ListNode prev=null;
        ListNode next=head.next;
        
        while(head!=null) {
            head.next=prev;
            // Move pointers
            prev=head;
            head=next;
            if (next!=null) {
                next=next.next;
            }
        }

        return prev;
    }
}
