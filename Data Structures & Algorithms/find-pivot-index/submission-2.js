class Solution {
    /**
     * @param {number[]} nums
     * @return {number}
     */
    pivotIndex(nums) {
        //prefix left and right sum
        //left sum :
        let n = nums.length;
        let r = nums.length-1;
        let leftSum = [0];
        for(let i=1; i < n; i++) {
            leftSum[i] = leftSum[i-1] + nums[i-1];
        }
        let rightSum = [];
        rightSum[r] = 0;
        for(let i = r-1; i >= 0; i--) {
            rightSum[i] = rightSum[i+1] + nums[i + 1];
        }
        for(let i =0; i < n; i++) {
            if(leftSum[i] == rightSum[i]) {
                return i;
            }
        }
        return -1;

    }
}
