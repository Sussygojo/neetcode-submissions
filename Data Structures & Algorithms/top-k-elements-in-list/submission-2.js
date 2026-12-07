class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        let freq = new Map();
        for(let num of nums) {
            if(!freq.has(num)) {
                freq.set(num, 1);
            } else {
                freq.set(num, freq.get(num) + 1);
            }
        }
        var entries = [...freq.entries()];
        entries.sort((a,b) => b[1] - a[1]);
        var res = [];
        for(let i=0; i<k;i++){
            res.push(entries[i][0]);
        }
        return res;
    }
}
