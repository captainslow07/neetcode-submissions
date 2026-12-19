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
    // PreOrder = Ro-L-R
    // InOrder = L-Ro-R
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return buildTree(
            new ArrayList<>(Arrays.stream(preorder).boxed().toList()),
            new ArrayList<>(Arrays.stream(inorder).boxed().toList())
        );
    }

    private TreeNode buildTree(List<Integer> preorder, List<Integer> inorder) {
        // Base Case
        if(preorder.size() == inorder.size()) {
            if (preorder.size()==0) {
                return null;
            } else if (preorder.size()==1) {
                return new TreeNode(preorder.get(0), null, null);
            }
        } else {
            return null;
        }
        // Root will always be first element of PreOrder
        TreeNode root = new TreeNode(preorder.get(0));
        // Find index of root in InOrder array
        int index = inorder.indexOf(root.val);
        int leftTreeSize = index;
        // Build Trees
        root.left = buildTree(preorder.subList(1, 1 + leftTreeSize), inorder.subList(0, index));
        root.right = buildTree(preorder.subList(1 + leftTreeSize, preorder.size()), inorder.subList(index + 1, inorder.size()));
        return root;
    }
}
