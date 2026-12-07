class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        if(nums[left] < nums[right]){
            // apply while for for sorted array
            // logic , if nums[mid] > target then target is in left else is in right.
        }
        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[left] == target){
                return left;
            } else if(nums[right] == target){
                return right;
            } else if(nums[mid] == target){
                return mid;
            }
            if(nums[left]< target && target < nums[mid]){
                right = mid - 1;
            } else{
                left =left + 1;
            }
        }
        return -1;
    }
}
