class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        if(nums[left] < nums[right]){
            return nums[0];
        }
        int lowest = Integer.MAX_VALUE;
        while(left <= right){
            int mid = left + (right - left)/2;
            int min = nums[mid];
                if(nums[mid] < nums[right]){
                    lowest = Math.min(min, lowest);
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            lowest = Math.min(min,lowest);
            
        }
        return lowest;
    }
}
