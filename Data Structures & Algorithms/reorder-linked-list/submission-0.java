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
    public void reorderList(ListNode head) {
        ListNode headCopy=head;
        ListNode lastElement = getLastElementOfReorderedList(headCopy);
        ListNode lastElementCopy=lastElement;
        ListNode endHead = reverseList(lastElementCopy);
        // Last element is common for both lists so skip duplicate occurrence
        ListNode l1=head;
        ListNode l2=endHead;
        mergeList(l1, l2);
    }

    private ListNode getLastElementOfReorderedList(ListNode head) {
        ListNode slow, fast;
        slow=fast=head;
        while(fast!=null && fast.next!=null) {
            slow=slow.next;
            if(fast.next!=null) {
                fast=fast.next.next;
            } else {
                break;
            }
            if (slow==fast) {
                break;
            }
        }
        return slow;
    }

    private ListNode reverseList(ListNode head) {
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

    private void printList(ListNode head) {
        while(head!=null) {
            System.out.print(head.val + " ");
            head=head.next;
        }
        System.out.println();
    }

    private void mergeList(ListNode l1, ListNode l2) {
        int counter=0;
        ListNode x, y;
        while (l1.next!=null && l2.next!=null) {
            //System.out.println(counter + ":" + l1.val + " " + l2.val + "; " + (l1!=null && l2!=null));
            if(counter%2==0) {
                x=l1.next;
                l1.next=l2;
                l1=x;
            } else {
                y=l2.next;
                l2.next=l1;
                l2=y;
            }
            counter++;
        }
        //System.out.println(counter + ":" + l1.val + " " + l2.val + "; " + (l1!=null && l2!=null));
    }
}
