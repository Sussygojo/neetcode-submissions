class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        var sarr = s.split("");
        var tarr = t.split("");
        sarr.sort();
        tarr.sort();
        if(sarr.join("") == tarr.join("")){
            return true;
        } else {
            return false;
        }
    }
}
