class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        mapp = {}
        for x in range(0,len(nums)):
            if(nums[x] in mapp) :
                return [mapp.get(nums[x]), x];
            mapp[target - nums[x]] = x 
        