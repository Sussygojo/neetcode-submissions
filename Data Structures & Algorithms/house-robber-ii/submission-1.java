class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        return Math.max(sol(nums,0,nums.length-2), 
        sol(nums,1,nums.length-1));
    }
    public int sol(int[] nums, int start, int end){
        int one = 0;
        int two = 0;
        for(int i=start; i<=end;i++){
            int money = Math.max(one + nums[i], two);
            one = two;
            two = money;
        }
        return two;
    }
}
