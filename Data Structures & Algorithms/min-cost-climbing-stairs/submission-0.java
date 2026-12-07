class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] nums = new int[cost.length + 1];
        System.arraycopy(cost,0,nums,0,cost.length);
        nums[cost.length] = 0;
        System.out.println(nums);
        for(int i= nums.length-3; i>=0; i--){
            nums[i] += Math.min(nums[i+1],nums[i+2]);
        }
        return Math.min(nums[0], nums[1]);
    }
}
