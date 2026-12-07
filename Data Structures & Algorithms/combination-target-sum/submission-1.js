class Solution {
    /**
     * @param {number[]} nums
     * @param {number} target
     * @returns {number[][]}
     */
    combinationSum(nums, target) {
        let res = [];
        let subset = [];
        this.dfs(nums,0,subset,res,target);
        return res;
    }

    dfs(nums, i, subset, res, target) {
        if(target === 0) {
            res.push([...subset]);
        } else if (target < 0 || i >= nums.length) {
            return;
        } else {
            subset.push(nums[i]);
            this.dfs(nums, i, subset, res, target - nums[i]);
            subset.pop();
            this.dfs(nums, i + 1, subset, res, target);

        }
        
    }
}
