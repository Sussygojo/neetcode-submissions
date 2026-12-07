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
    int count = 0;
    public int goodNodes(TreeNode root) {
        if(root == null){
            return 0;
        }
        int max = root.val;
        TreeNode curr = root;
        dfs(curr,max);
        return count;
    }
    public  void dfs (TreeNode curr, int max){
        if(curr == null){
            return;
        }
        if(curr.val >= max){
            max = curr.val;
            count++;
        }
        dfs(curr.left, max);
         dfs(curr.right,max);
      
        
    }
}
