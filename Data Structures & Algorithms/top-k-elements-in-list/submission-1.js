class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        var map = new Map();
        for(let i=0; i<nums.length; i++){
            if(map.has(nums[i])){
                map.set(nums[i], map.get(nums[i]) + 1);
            } else {
                map.set(nums[i],1);
            }
        }
        var entries = [...map.entries()];
        entries.sort((a,b) => b[1] - a[1]);
        var res = [];
        for(let i=0; i<k;i++){
            res.push(entries[i][0]);
        }
        return res;
    }
}
