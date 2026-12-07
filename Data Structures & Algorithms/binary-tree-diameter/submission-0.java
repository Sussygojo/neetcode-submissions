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
    int res = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return res;
    }
    int dfs(TreeNode root){
        if(root == null){
            return 0;
        }
        int lh = dfs(root.left);
        int rh = dfs(root.right);
        // max height of this node will be lh + rh + 2, why 2 ? because lh is the height of the left node
        // rh is the height of the right node, then you have to add the the two left adn right nodes
        // thus 2;
        res = Math.max(res, lh + rh);
        return Math.max(lh,rh) + 1;

    }
}
