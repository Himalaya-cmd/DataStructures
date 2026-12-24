class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == word.charAt(0)){
                    if(find(i, j, 0, n, m, board, word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean find(int u, int v, int idx, int n, int m, char[][] board, String word) {
        if(idx == word.length()) return true;
        if(u < 0 || v < 0 || u >= n || v >= m || board[u][v] != word.charAt(idx)) {
            return false;
        }
        char temp = board[u][v];
        board[u][v] = '#';
        boolean found = find(u + 1, v, idx + 1, n, m, board, word) ||
                        find(u - 1, v, idx + 1, n, m, board, word) ||
                        find(u, v + 1, idx + 1, n, m, board, word) ||
                        find(u, v - 1, idx + 1, n, m, board, word);
        board[u][v] = temp;
        return found;
    }
}