class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }
        fill(board, 0, n, ans);
        return ans;
    }
    void fill(char[][] board,int col, int n,List<List<String>> ans){
        if(col == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(isSafe(board,row,col,n)){
                board[row][col]='Q';
                fill(board,col+1,n,ans);
                board[row][col]='.';
            }
        }
    }
    boolean isSafe(char[][] board,int horiz,int vert,int n){
        int i=horiz,j=vert;
        for(int k=0;k<j;k++){
            if(board[i][k]=='Q')return false;
        }
        while(i>=0 && j>=0){
            if(board[i--][j--]=='Q')return false;
        }
        i=horiz;
        j=vert;
        while(i<n && j>=0){
            if(board[i++][j--]=='Q')return false;
        }
        return true;
    }
}