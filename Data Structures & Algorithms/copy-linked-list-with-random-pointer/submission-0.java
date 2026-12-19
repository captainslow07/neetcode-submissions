/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        // Base case for list of zero size
        if(head==null) return null;
        // Create deep copy without random pointers for now
        HashMap<Node, Node> nodeMap=deepCopyBasicList(head);
        updateRandomPointers(nodeMap, head);
        return nodeMap.get(head);
    }

    private HashMap<Node, Node> deepCopyBasicList(Node head) {
        HashMap<Node, Node> nodeMap = new HashMap<>();

        Node current,next, currentCopy, nextCopy;
        current=head;
        next=current.next;
        currentCopy=new Node(head.val);
        nextCopy=null;

        while(current!=null) {
            nodeMap.put(current, currentCopy);
            nextCopy=next!=null?new Node(next.val):null;
            currentCopy.next=nextCopy;
            // Move pointers
            current=next;
            next=next!=null?next.next:null;
            currentCopy=nextCopy;
        }

        return nodeMap;
    }

    private void updateRandomPointers(HashMap<Node, Node> nodeMap, Node head) {
        Node headCopy=nodeMap.get(head);
        while(head!=null) {
            headCopy.random=head.random!=null?nodeMap.get(head.random):null;
            head=head.next;
            headCopy=headCopy.next;
        }
    }

}
