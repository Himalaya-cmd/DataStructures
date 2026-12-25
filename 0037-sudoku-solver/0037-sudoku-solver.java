class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char c='1';c<='9';c++){
                        if(isSafe(board,c,i,j)){
                            board[i][j] = c;
                            if(solve(board)){
                                return true;
                            }else{
                                board[i][j] = '.';
                            }
                        }
                    }
                    // for loop khtm mtlb koi bhee valid nhi mila
                    return false;
                }
            }
        }
        return true;
    }
    boolean isSafe(char[][] board, char c,int i,int j){
        for(int k=0;k<9;k++){
            if(board[i][k]==c)return false;
            if(board[k][j]==c)return false;
            if(board[3*(i/3) + k/3][3*(j/3)+k%3]==c)return false;
        }
        return true;
    }
}