/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    int c;

    class Node {
        TreeNode node;
        TreeNode parent;
        int maxVal;
        Node(TreeNode node, TreeNode parent, int maxVal) {
            this.node=node;
            this.parent=parent;
            this.maxVal=maxVal;
        }
    }

    public int goodNodes(TreeNode root) {
        // Base cases
        if (root==null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        // Create new updated Node
        c=1;
        Node r = new Node(root, null, root.val);
        buildNodesNetwork(r);
        return c;
    }

    public void buildNodesNetwork(Node root) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();
            while(size!=0) {
                Node y = q.poll();
                if (y.node!=null) {
                    if (y.node.left!=null) {
                        Node l = new Node(y.node.left, y.node, Math.max(y.maxVal, y.node.left.val));
                        if (l.maxVal==l.node.val) {
                            c++;
                        }
                        q.add(l);
                    }
                    if (y.node.right!=null) {
                        Node r = new Node(y.node.right, y.node, Math.max(y.maxVal, y.node.right.val));
                        if (r.maxVal==r.node.val) {
                            c++;
                        }
                        q.add(r);
                    }
                }
                size--;
            }
        }
    }
}
