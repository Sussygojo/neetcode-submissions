class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length-1;
        int[] nums = new int[2];
        while(left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target){
                nums[0] = left + 1;
                nums[1] = right + 1;
                break;
            }
            if(sum > target){
                right--;
            } else {
                left++;
            }
        }
        return nums;
    }
}
