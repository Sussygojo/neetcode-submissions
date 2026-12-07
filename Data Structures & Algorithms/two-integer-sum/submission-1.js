class Solution {
    /**
     * @param {number[]} nums
     * @param {number} target
     * @return {number[]}
     */
    twoSum(nums, target) {
        var map = new Map();
        for(let i=0; i<nums.length;i++){
            let num = nums[i];
            if(map.has(target-num)){
                return [map.get(target-num),i]
            }
            map.set(num, i);
        }
    }
}
