class Solution {
    productExceptSelf(nums) {
        if (nums.length === 0) return nums;

        let leftsum = [1];
        for (let i = 1; i < nums.length; i++) {
            leftsum[i] = leftsum[i - 1] * nums[i - 1];
        }

        let rightsum = [];
        let current = 1;
        for (let i = nums.length - 1; i >= 0; i--) {
            rightsum[i] = current;
            current *= nums[i];
        }

        let arr = [];
        for (let i = 0; i < nums.length; i++) {
            arr[i] = leftsum[i] * rightsum[i];
        }

        return arr;
    }
}
