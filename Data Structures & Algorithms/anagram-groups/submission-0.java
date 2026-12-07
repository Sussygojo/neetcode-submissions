class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str: strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String word = new String(chars);
            map.computeIfAbsent(word, k -> new ArrayList<>()).add(str);
        }
        List<List<String>> values =new ArrayList<>(map.values());
        return values;
    }
}
