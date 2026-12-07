class Solution {
    /**
     * @param {number[]} numbers
     * @param {number} target
     * @return {number[]}
     */
    twoSum(numbers, target) {
        var n = numbers.length;
        var left = 0;
        var right = n-1;
        while(left < right) {
            var sum = numbers[left] + numbers[right];
            if(sum > target){
                right--;
            } else if(sum < target){
                left++;
            } else if(sum == target){
                return [left+1,right+1];
            }
        }
        return [];
    }
}
