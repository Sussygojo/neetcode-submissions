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
    boolean Balanced = true;
    public boolean isBalanced(TreeNode root) {
        dfs(root);
        return Balanced;
    }
    int dfs(TreeNode root){
        if(root == null){
            return 0;
        }
        int lh = dfs(root.left);
        int rh = dfs(root.right);
        int depth = Math.abs(lh - rh);
        if(depth > 1){
            Balanced = false;
        }
        return Math.max(lh,rh) + 1;
    }
}
