class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while(left < right){
            int mid = (left + right)/2;
            int ele = nums[mid];
            if(ele == target){
                return mid;
            }else if(ele > target){
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
