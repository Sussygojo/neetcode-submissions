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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root == null){
            return list;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for(int i=0; i<size;i++){
                TreeNode popped = q.poll();
                level.add(popped.val);
                if(popped.left != null){
                    q.add(popped.left);
                }
                if(popped.right != null){
                    q.add(popped.right);
                }
            }
            list.add(level);
        }
        return list;
        // first you add the root
        //then you create new list, add root then add root.left and root.right then move pointer
        // to next level
    }
}
