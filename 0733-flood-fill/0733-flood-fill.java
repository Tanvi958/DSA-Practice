class Solution {
    private void dfs(int row,int col,int [][]ans,int [][]image,int newcolor,int[]delRow,int[]delCol,int initial_color)
    {   int n=image.length;
        int m=image[0].length;
        ans[row][col]=newcolor;
        for(int i=0;i<4;i++)
        {
            int nrow=row+delRow[i];
            int ncol=col+delCol[i];

             if(nrow >= 0 && nrow < n &&
               ncol >= 0 && ncol < m &&
               image[nrow][ncol] == initial_color &&
               ans[nrow][ncol] != newcolor) 
               
            {
                dfs(nrow,ncol,ans,image,newcolor,delRow,delCol,initial_color);
            }
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int initial_color=image[sr][sc];
        int [][]ans=image;
        int delRow[]={-1,0,+1,0};
        int delCol[]={0,+1,0,-1};
        dfs(sr,sc,ans,image,color,delRow,delCol,initial_color);
        return ans;
    }
}