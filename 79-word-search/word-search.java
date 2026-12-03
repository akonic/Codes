class Solution {
    boolean dfs(char[][] board,boolean[][] vis, String word,int i,int j,int k)
    {
        if(k==word.length())
        {
            return true;
        }
        //vis[i][j]=true;
        if(i+1<board.length && !vis[i+1][j] && word.charAt(k)==board[i+1][j])
        {
            vis[i+1][j]=true;
            if(dfs(board,vis,word,i+1,j,k+1))
            {
                return true;
            }
            vis[i+1][j]=false;
        }
        if(j+1<board[0].length && !vis[i][j+1] && word.charAt(k)==board[i][j+1])
        {
            vis[i][j+1]=true;
            if(dfs(board,vis,word,i,j+1,k+1))
            {
                return true;
            }
            vis[i][j+1]=false;
        }
        if(i-1>=0 && !vis[i-1][j] &&  word.charAt(k)==board[i-1][j])
        {
            vis[i-1][j]=true;
            if(dfs(board,vis,word,i-1,j,k+1))
            {
                return true;
            }
            vis[i-1][j]=false;
        }
        if(j-1>=0 && !vis[i][j-1] && word.charAt(k)==board[i][j-1])
        {
            vis[i][j-1]=true;
            if(dfs(board,vis,word,i,j-1,k+1))
            {
                return true;
            }
            vis[i][j-1]=false;
        }
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(board[i][j]==word.charAt(0))
                {
                    boolean[][] vis = new boolean[n][m];
                    vis[i][j]=true;
                    if(dfs(board,vis,word,i,j,1))
                    {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}