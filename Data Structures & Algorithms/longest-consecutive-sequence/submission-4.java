class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int maxCount = 0;
        int count = 1;
        if(nums.length == 0){
            return 0;
        }
        for(int i=0; i<nums.length-1;i++){
            if(nums[i] == nums[i+1]){
                continue;
            }
            if(nums[i] + 1 == nums[i+1]){
                count++;
                if(maxCount < count){
                    maxCount = count;
                } 
            } else {
                count = 1;
            }
        }
        maxCount = Math.max(maxCount, count);
        return maxCount;

    }
}
