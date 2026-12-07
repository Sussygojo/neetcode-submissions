class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()){
            return false;
        }
        // Map<Character, Integer> map = new HashMap,>();
        // for(char ch: s1.toCharArray()){
        //     map.put(ch, map.getOrDefault(ch, 0) + 1);
        // }
        char[] chars = s1.toCharArray();
        Arrays.sort(chars);
        int left = 0;
        int right = s1.length() ;
        while(right <= s2.length()){
            String sub = s2.substring(left,right);
            char[] arr = sub.toCharArray();
            Arrays.sort(arr);
            boolean isSame = Arrays.equals(chars, arr);
            if(isSame){
                return true;
            }else {
                left++;
                right++;
            }
        }
        return false;
        
    }
}
