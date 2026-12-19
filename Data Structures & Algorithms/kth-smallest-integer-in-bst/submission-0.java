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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> x = new ArrayList<>();
        preOrderTraversal(root,x);
        return x.get(k-1);
    }

    // Left - Root - Right will be an an increasing order
    private void preOrderTraversal(TreeNode root, List<Integer> x) {
        if (root == null) {
            return;
        }
        preOrderTraversal(root.left,x);
        x.add(root.val);
        preOrderTraversal(root.right,x);
    }
}
