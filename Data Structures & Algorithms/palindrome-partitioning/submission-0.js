

/**
 
 * So at every iteration, i can partition the string if its a palindrome or i can continue without partitioing. 
 */

class Solution {
    /**
     * @param {string} s
     * @return {string[][]}
     */

    checkPalin(str, left, right) {
        while(left < right) {
            if(str[left] !== str[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    partition(s) {
        let res = [];
        let n = s.length;
        this.backtrack(s, 0, [], res);
        return res;

    }

    backtrack(s, start, curr, res) {
        if(start == s.length) {
            res.push([...curr]);
            return;
        }
        for(let end = start; end < s.length; end++) {
            if(this.checkPalin(s, start, end)) {
                curr.push(s.substring(start, end + 1));
                
                this.backtrack(s, end + 1, curr, res);
                
                curr.pop()
            }
        }
    }
}
