class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        if n == 0:
            return 0
        leftHeight = [0] * n
        rightHeight = [0] * n
        leftHeight[0] = height[0]
        rightHeight[n-1] = height[n-1]
        for x in range(1,n):
            leftHeight[x] = max(height[x], leftHeight[x-1])
        for x in range(n-2,-1,-1):
            rightHeight[x] = max(height[x], rightHeight[x + 1])
        res = 0
        for x in range(n):
            res += min(leftHeight[x], rightHeight[x]) - height[x]
        return res
        