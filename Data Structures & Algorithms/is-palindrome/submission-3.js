class Solution {
    /**
     * @param {string} s
     * @return {boolean}
     */
    isPalindrome(s) {
        s = s.replaceAll(/[^a-zA-z0-9]/g, "");
        var slow = s.toLowerCase()
        var str = s.toLowerCase().split(" ").join("");
        var reversed = slow.split("").reverse().join("");
        console.log(reversed);
        console.log(str);
        if(str === reversed){
            return true;
        } else {
            return false;
        }
    }
}
