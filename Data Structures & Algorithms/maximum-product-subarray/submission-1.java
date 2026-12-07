class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int currMin = 1, currMax = 1;
        for(int num: nums){
            int number = currMax * num;
            currMax = Math.max(Math.max(num * currMax, num * currMin),num);
            currMin = Math.min(Math.min(num*currMin,number),num);
            res = Math.max(res,currMax);
        }
        return res;
    }
}
