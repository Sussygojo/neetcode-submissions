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
    PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
    public int kthSmallest(TreeNode root, int k) {
        TreeNode curr = root;
        dfs(curr, k);
        return pq.poll();
    }
    public void dfs(TreeNode root, int k){
        if(root == null) return;
        pq.add(root.val);
        while(pq.size() > k){
            pq.poll();
        }
        dfs(root.left,k);
        dfs(root.right,k);
    }
}
