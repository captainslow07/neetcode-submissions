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
        int len=getLength(head);
        int nodeIndexToRemove = len-n;
        return removeNode(head, nodeIndexToRemove, len);
    }

    private int getLength(ListNode head) {
        int len=0;
        while(head!=null) {
            head=head.next;
            len++;
        }
        return len;
    }

    private ListNode removeNode(ListNode head, int index, int len) {
        // Base case
        if(index==0 && len==1) return null;
        if(index==0 && len>1) return head.next;
        
        int count=0;
        ListNode headCopy=head;
        while(head!=null && count+1!=index) {
            head=head.next;
            count++;
        }
        if (head!=null && head.next!=null) {
            head.next=head.next.next;
        }
        return headCopy;
    }
}
