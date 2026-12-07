class Solution {
    /**
     * @param {character[][]} board
     * @param {string} word
     * @return {boolean}
     */
    exist(board, word) {
        const path = new Set();
        const rows = board.length;
        const cols = board[0].length;
        const traverse = (x,y,i) => {
            if(i === word.length) {
                return true;
            }
            if(x < 0 || y < 0 ||
            x >= rows || y >= cols ||
            board[x][y] != word[i] || 
            path.has(`${x}, ${y}`)
            ) {
                return false;
            }
            path.add(`${x}, ${y}`);

            const res = 
            traverse(x + 1, y, i + 1) ||
            traverse(x - 1, y, i + 1) ||
            traverse(x , y + 1, i + 1) ||
            traverse(x , y - 1, i + 1);
            path.delete(`${x}, ${y}`)
            return res;
        }

        for(let i = 0; i < board.length; i++){ 
            for(let j = 0; j < board[0].length; j++) {
                if(traverse(i, j, 0)) return true;
            }
        }
        return false;
    }

}
