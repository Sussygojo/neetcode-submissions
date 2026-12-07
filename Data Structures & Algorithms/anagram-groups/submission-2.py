class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        mapp = {}
        res = []

        for x in strs:
            alpha = ''.join(sorted(x))
            if alpha not in mapp:
                mapp[alpha]  = [x]
            else :
                mapp.get(alpha).append(x)
        
        for x in mapp:
            res.append(mapp.get(x))
        return res
        