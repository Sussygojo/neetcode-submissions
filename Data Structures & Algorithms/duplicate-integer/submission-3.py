class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        og = set()
        for x in nums:
            if(x in og):
                return True;
            og.add(x);
        return False;
        