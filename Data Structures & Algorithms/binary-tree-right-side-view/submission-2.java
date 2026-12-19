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
    public List<Integer> rightSideView(TreeNode root) {
        return levelOrder(root);
    }

    private List<Integer> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        /*List<List<Integer>> res = new ArrayList<>();
        List<Integer> x;*/
        List<Integer> r = new ArrayList<>();
        if (root!=null) {
            q.add(root);
        }
        while(!q.isEmpty()) {
            int size = q.size();
            //x = new ArrayList<>(size);
            while(size!=0) {
                TreeNode y = q.poll();
                if (y!=null) {
                    //x.add(y.val);
                    if (y.left!=null) {
                        q.add(y.left);
                    }
                    if (y.right!=null) {
                        q.add(y.right);
                    }
                }
                if (size==1) {
                    r.add(y.val);
                }
                size--;
            }
            /*if (x.size()>0) {
                res.add(x);
            }*/
        }
        return r;
    }
}
