class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        freq = {}
        for x in nums:
            if x not in freq:
                freq[x] = 1
            else:
                freq[x] += 1
        freqSorted = dict(sorted(freq.items(),key=lambda item: item[1], reverse=True))
        freq_list = list(islice(freqSorted, k))
        return freq_list


        
        