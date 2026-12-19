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

    class NodeAux {
        TreeNode node;
        int leftHeight;
        int rightHeight;
        int diameter;

        NodeAux(TreeNode node) {
            this.node=node;
            leftHeight=-1;
            rightHeight=-1;
            diameter=-1;
        }
        NodeAux(TreeNode node, int leftHeight, int rightHeight, int diameter) {
            this.node=node;
            this.leftHeight=leftHeight;
            this.rightHeight=rightHeight;
            this.diameter=diameter;
        }
    }

    public int diameterOfBinaryTree(TreeNode root) {
        NodeAux x = diameterHelper(new NodeAux(root));
        return x.diameter-1;
    }

    private NodeAux diameterHelper(NodeAux root) {
        // Base Case
        if (root==null || root.node==null) {
            return null;
        }
        if(root!=null && root.node!=null && root.node.left==null && root.node.right==null) {
            return new NodeAux(root.node, 0, 0, 1);
        }
        // Get left and right details
        NodeAux left = diameterHelper(new NodeAux(root.node.left));
        NodeAux right = diameterHelper(new NodeAux(root.node.right));
        // Computations
        int leftHeight = left!=null? Math.max(left.leftHeight, left.rightHeight)+1: 0;
        int rightHeight = right!=null? Math.max(right.leftHeight, right.rightHeight)+1: 0;
        int diameter = Math.max(
            Math.max(
                left!=null? left.diameter:0,
                right!=null? right.diameter:0
            ),
            leftHeight+rightHeight+1
        );
        return new NodeAux(root.node, leftHeight, rightHeight, diameter);
    }
}
