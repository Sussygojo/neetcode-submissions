class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int count = 0;
        int[] fin = new int[nums.length];
        for(int n : nums){
            if(n == 0){
                count++;
                continue;
            }
            total *= n;
        }
        if(count == 0){
            for(int i=0; i<nums.length;i++){
                fin[i] = total/nums[i];
            }
        } else if(count == 1){
            for(int i=0; i<nums.length;i++){
                if(nums[i] != 0){
                    fin[i] = 0;
                    continue;
                }
                fin[i] = total;
            }
        } else if(count > 1){
            for(int i=0; i<nums.length;i++){
                fin[i] = 0;
            }
        }
        return fin;

    }
}  
