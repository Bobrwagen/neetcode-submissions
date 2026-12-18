class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rowSet = new HashSet[9];
        HashSet<Character>[] colSet = new HashSet[9];
        HashSet<Character>[] gridSet = new HashSet[9];
        for(int i = 0; i < 9; i++) {
            rowSet[i] = new HashSet<>();
            colSet[i] = new HashSet<>();
            gridSet[i] = new HashSet<>();
        }
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.') continue;
                int box = (i / 3) * 3 + j / 3;
                if(rowSet[i].contains(board[i][j]) 
                || colSet[j].contains(board[i][j])
                || gridSet[box].contains(board[i][j])){
                    return false;
                }
                rowSet[i].add(board[i][j]);
                colSet[j].add(board[i][j]);
                gridSet[box].add(board[i][j]);
            }
        }
        return true;
    }
}
