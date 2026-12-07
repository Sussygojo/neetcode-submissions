# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        if not root:
            return True
        def dfs(root):
            nonlocal res
            if not root :
                return 0
            lh = dfs(root.left)
            rh = dfs(root.right)
            if (lh == -1 or rh == -1):
                return -1;
            res = abs(lh - rh)
            if(res > 1):
                return -1
            return 1 + max(lh,rh)
        res = dfs(root)
        return res != -1
        


        