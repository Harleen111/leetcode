class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    public boolean solve(char[][] board){
        for(int row=0;row<9;row++){
            for(int col=0;col<9;col++){
                if(board[row][col]=='.'){
                    for(char num='1';num<='9';num++){
                        if(issafe(board,row,col,num)){
                            board[row][col]=num;
                            if(solve(board)) return true;
                            board[row][col]='.';
                        }
                    }
                  return false;  
                }
            }
        }
        return true;
    }
    public boolean issafe(char[][] board,int row,int col,char num){
        for(int i=0;i<9;i++){
            if(board[i][col]==num) return false;
        }
        for(int i=0;i<9;i++){
            if(board[row][i]==num) return false;
        }
        int startrow=row-row%3;
        int startcol=col-col%3;
        for(int i=startrow;i<startrow+3;i++){
            for(int j=startcol;j<startcol+3;j++){
                if(board[i][j]==num) return false;
            }
        }
        return true;
    }

    
}