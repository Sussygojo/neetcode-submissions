class Solution {
    public int rob(int[] nums) {
        int one = 0;
        int two = 0;
        if(nums.length == 0) return 0;
        if(nums.length == 1){
            return nums[0];
        }
        for(int num: nums){
            int temp = two;
            two = Math.max(two, one + num);
            one = temp;
        }
        return two;
    }
}
