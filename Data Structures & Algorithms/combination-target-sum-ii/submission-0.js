class Solution {
    /**
     * @param {number[]} candidates
     * @param {number} target
     * @return {number[][]}
     */
    combinationSum2(candidates, target) {
        candidates.sort();
        let res = [];
        let curr = [];
        this.dfs(candidates, 0, res, curr, target);
        console.log(candidates);
        return res;
    }

    dfs(candidates,i,res,curr,target) {
        if(target === 0) {
            res.push([...curr]);
        } else if(target < 0 || i >= candidates.length) {
            return;
        } else {
            curr.push(candidates[i]);
            this.dfs(candidates, i+1, res, curr, target - candidates[i]);
            let popped = curr.pop();
            while(popped == candidates[i+1]){
                i++;
            }
            this.dfs(candidates, i+1, res, curr, target);
        }
    }


}
