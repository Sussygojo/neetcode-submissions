class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs) {
        const res = {};
        for(let s of strs){
            const sarr = s.split("").sort().join("");
            if(!res[sarr]){
                res[sarr] = [];
            }
            res[sarr].push(s);
        }
        return Object.values(res);
    }
}
