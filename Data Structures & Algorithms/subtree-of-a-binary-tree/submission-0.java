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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root==null && subRoot==null) {
            return true;
        } else if (root==null && subRoot!=null || root!=null && subRoot==null) {
            return false;
        }
        if(!isSameTree(root, subRoot)) {
            boolean l=isSubtree(root.left, subRoot);
            boolean r=isSubtree(root.right, subRoot);
            return l||r;
        }
        return true;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) {
            return true;
        } else if (p==null && q!=null || p!=null && q==null) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right) && p.val==q.val;
    }
}
