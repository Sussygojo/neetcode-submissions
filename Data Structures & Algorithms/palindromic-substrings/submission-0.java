class Solution {
    public int countSubstrings(String s) {
        int result = 0;
        for(int i=0; i<s.length(); i++){
            int count1 = expand(s,i,i);
            int count2 = expand(s,i,i+1);
            result += count1 + count2;
        }
        return result;
    }
    public int expand(String s, int left, int right){
        int count = 0;
        while(left >=0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
            count++;
        }
        return count;
    }
}
