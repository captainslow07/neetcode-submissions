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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int sum=0, carry=0;
        ListNode head=new ListNode();
        ListNode headCopy=head;
        while(l1!=null && l2!=null) {
            sum=l1.val+l2.val+carry;
            carry=sum/10;
            sum=sum%10;
            head.next=new ListNode(sum);
            // Move forward
            head=head.next;
            l1=l1.next;
            l2=l2.next;
        }
        while(l1!=null) {
            sum=l1.val+carry;
            carry=sum/10;
            sum=sum%10;
            head.next=new ListNode(sum);
            // Move forward
            head=head.next;
            l1=l1.next;
        }
        while(l2!=null) {
            sum=l2.val+carry;
            carry=sum/10;
            sum=sum%10;
            head.next=new ListNode(sum);
            // Move forward
            head=head.next;
            l2=l2.next;
        }
        if (carry>0) {
            head.next = new ListNode(carry);
        }
        return headCopy.next;
    }

    /*private ListNode reverseList(ListNode head) {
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
    }*/
}
