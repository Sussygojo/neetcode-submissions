class Solution {
    /**
     * @param {number} n
     * @return {string[]}
     */
    generateParenthesis(n) {
        let res = [];
        this.combinations(n, 0, 0, "", res);
        return res;
    }
    combinations(n, open, close, str, res) {
        if(close > open || open > n) {
            return;
        } else if (str.length == 2*n) {
            res.push(str);
        } else {
            str = str + "(";
            this.combinations(n, open + 1, close, str, res);
            str = str.slice(0, -1);
            str = str + ")";
            this.combinations(n, open, close + 1, str, res);
        }

    }
}
