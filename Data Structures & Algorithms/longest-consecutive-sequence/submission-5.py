class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        mySet = set(nums)
        maxCount = 0
        for x in mySet:
            if((x-1) not in mySet):
                length = 1
                while(x + length) in mySet:
                    length += 1
                maxCount = max(length, maxCount)
        return maxCount
            
        
        