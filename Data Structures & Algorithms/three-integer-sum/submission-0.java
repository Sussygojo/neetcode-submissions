class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0; i<nums.length;i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int left = i+1;
            int right = nums.length-1;
            while(left < right){
                int threeSum = nums[i] + nums[left] + nums[right];
                if(threeSum > 0){
                    right--;
                } else if(threeSum < 0){
                    left++;
                } else {
                    List<Integer> sumarr = new ArrayList<>(Arrays.asList(nums[i],nums[left],nums[right]));
                    list.add(sumarr);
                    left++;
                    while(nums[left] == nums[left-1] && left<right){
                        left++;
                    }
                }
            }
        }
        return list;
    }
}
