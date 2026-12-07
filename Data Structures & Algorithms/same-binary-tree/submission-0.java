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
    ArrayList<Integer> list1 = new ArrayList<>();
    ArrayList<Integer> list2 = new ArrayList<>();
    public boolean isSameTree(TreeNode p, TreeNode q){
        move(p,list1);
        move(q,list2);
        if(list1.equals(list2)){
            return true;
        } else {
            return false;
        }
    }
    public void move(TreeNode root, ArrayList<Integer> list){
        if(root == null){
            list.add(null);
            return;
        }
        list.add(root.val);
        move(root.left, list);
        move(root.right, list);
        

    }
}
