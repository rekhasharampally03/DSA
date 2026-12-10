class Solution {
    public boolean solve(char[][] board,String word,boolean[][] visited){
        for(int i=0;i<board.length;i++){
            for( int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(compute(i,j,board,word,0,visited)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean compute(int i,int j,char[][] board,String word,int index,boolean[][] visited){
        if(index==word.length()){
            return true;
        }
        if(i<0||j<0||i>=board.length||j>=board[0].length||word.charAt(index)!=board[i][j]||visited[i][j]){
            return false;
        }
        visited[i][j]=true;
        boolean l=compute(i+1,j,board,word,index+1,visited);
        boolean r=compute(i-1,j,board,word,index+1,visited);
        boolean d=compute(i,j+1,board,word,index+1,visited);
        boolean u=compute(i,j-1,board,word,index+1,visited);
        visited[i][j]=false;
        return r||l||u||d;

    }
    public boolean exist(char[][] board, String word) {
        boolean[][] visited=new boolean[board.length][board[0].length];
        return solve(board,word,visited);
        
    }
}