class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Integer> set = new HashSet<>();
        //row wise first
        for(int i=0; i < 9; i++){
            for(int j=0; j<9;j++){
                if(board[i][j] == '.'){
                    continue;
                }
                int ele = board[i][j] - '0';
                if( set.contains(ele)){
                    return false;
                }
                set.add(ele);
            }
            set.clear();
        }
        //column wise 
        for(int j=0; j<9;j++){
            for(int i=0; i<9; i++){
                 if(board[i][j] == '.'){
                    continue;
                }
                int ele = board[i][j] - '0';
                if( set.contains(ele)){
                    return false;
                }
                set.add(ele);
            }
            set.clear();
        }
        // box wise 
        for(int row=0; row < 7; row += 3){
            for(int col=0; col< 7; col += 3){
                    set.clear();
                for(int i= row; i<row+3; i++){
                    for(int j=col; j<col+3; j++){
                        if(board[i][j] == '.'){
                            continue;
                        }
                        int ele = board[i][j] - '0';
                        if(set.contains(ele)){
                            return false;
                        }
                        set.add(ele);
                    }
                }
            }
        }
        return true;

    }
}
