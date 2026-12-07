class Solution {
    /**
     * @param {number[]} nums
     * @return {number[][]}
     */
    permute(nums) {
        let res = [];
        let n = nums.length;
        let bool = Array(n).fill(false);
        backtrack(nums, [], bool);
        return res;

        function backtrack(nums, perm, pick) {
            if(perm.length === nums.length) {
                res.push([...perm]);
                return;
            }
            for(let i=0; i < nums.length; i++) {
                if(!pick[i]) {
                    perm.push(nums[i]);
                    pick[i] = true;
                    backtrack(nums,perm,pick);
                    perm.pop();
                    pick[i] = false;
                }
            }
        }

    }


}
