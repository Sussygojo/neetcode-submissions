class Solution {
    /**
     * @param {number[]} nums
     * @return {number[][]}
     */
    subsetsWithDup(nums) {
        nums.sort();
        let res = [];
        this.dfs(nums, 0, [], res);
        return res;
    }

    dfs(nums, i, subset, res) {
        if(i >= nums.length) {
            res.push([...subset]);
            return;
        }
        subset.push(nums[i]);
        this.dfs(nums, i + 1, subset, res);
        let popped = subset.pop();
        while(popped == nums[i+1]) {
            i++;
        }
        this.dfs(nums, i + 1, subset,res);
    }
}
