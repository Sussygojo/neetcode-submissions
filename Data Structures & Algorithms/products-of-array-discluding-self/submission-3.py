class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        # left sum and right sum
        n = len(nums)
        leftSum = [0] * n
        rightSum = [0] * n
        res = [0] * n
        leftSum[0] = rightSum[n-1] = 1
        for i in  range(1,n):
            leftSum[i] = (leftSum[i-1] * nums[i-1])
        for i in  range(len(nums)-2, -1, -1):
            rightSum[i] = nums[i+1] * rightSum[i+1]
        for i in range(n):
            res[i] = leftSum[i] * rightSum[i]
        return res

        