class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        let sarr = s.split("");
        let tarr = t.split("");
        sarr.sort();
        tarr.sort();
        if(sarr.length != tarr.length) {
            return false;
        }
        for(let i=0; i < sarr.length; i++) {
            if(sarr[i] != tarr[i]) {
                return false;
            }
        }
        return true;
        
    }
}
