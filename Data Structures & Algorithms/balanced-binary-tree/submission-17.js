/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     constructor(val = 0, left = null, right = null) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    /**
     * @param {TreeNode} root
     * @return {boolean}
     */
    isBalanced(root) {
        if (root == null) return true;
        let res = this.dfs(root);
        return res != -1;
    }

    dfs(root) {
        if (root == null) {
            return 0;
        }
        let lh = this.dfs(root.left);
        let rh = this.dfs(root.right);
        if(lh == -1 || rh == -1) {
            return -1;
        }
        let res = Math.abs(lh - rh)
        if(res > 1){
            return -1
        }
        return 1 + Math.max(rh,lh);
    }
}
