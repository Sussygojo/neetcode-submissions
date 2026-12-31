class Solution:
    def permute(self, nums: List[int]) -> List[List[int]]:
        # say array is like [1,1,2,3]
        # the end condition will be when i = len(nums)
        #temp list, boolen array of size n.
        # since we are going to change the boolean array, must include it in the backtrcking fucntion.
        # bktck fn : (i, curr, included)
        # base condition to terminate the recursion : when the temp list has all elements 
        # So : if len(curr) = len(nums), then add and terminate
        # RES is the final array we  will return
        res = []
        n = len(nums)
        included = [False] * n
        def dfs(curr,nums, included):
            if len(curr) == len(nums):
                res.append(curr.copy())
                return
            for x in range(n):
                if not included[x]:
                    curr.append(nums[x])
                    included[x] = True
                    dfs(curr,nums, included)
                    curr.pop()
                    included[x] = False
        dfs([],nums, included)
        return res
        