class Solution {
    public boolean isValidSudoku(char[][] board) {
      int columns=board.length;
      int rows=board[0].length;
      for(int i=0;i<rows;i++){
        HashSet<Character>hs=new HashSet<>();
        for(int j=0;j<columns;j++){
            if(board[i][j]=='.'){
                continue;
            }
            if(hs.contains(board[i][j])){
                return false;
            }else{
                hs.add(board[i][j]);
            }
        }
      }
      for(int j=0;j<rows;j++){
        HashSet<Character>hs=new HashSet<>();
        for(int i=0;i<columns;i++){
             if(board[i][j]=='.'){
                continue;
            }
            if(hs.contains(board[i][j])){
                return false;
            }else{
                hs.add(board[i][j]);
            }
        }
      }
      for(int i=0;i<rows;i++){
        HashSet<Character>hs=new HashSet<>();
        for(int j=0;j<columns;j++){
            int row = 3 * (i / 3) + j / 3;
            int col = 3 * (i % 3) + j % 3;
             if(board[row][col]=='.'){
                continue;
            }
            if(hs.contains(board[row][col])){
                return false;
            }else{
                hs.add(board[row][col]);
            }
        }
      }
      return true;
    }
}



