class Solution {
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> sub = new ArrayList<>();
        backtrack(nums, 0, sub);
        return list;
    }
    public void  backtrack(int[]nums, int idx, List<Integer> sub){
        //two decisions : to add and to not to add
        // recursively add evey element first : 
        // add element to list
        if(idx >= nums.length){
            list.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[idx]);
        backtrack(nums, idx+1, sub);
        sub.remove(sub.size()-1);
        backtrack(nums,idx+1,sub);

    }
}
