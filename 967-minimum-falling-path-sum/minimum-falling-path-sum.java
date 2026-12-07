class Solution {
    int fun(int[][] grid,int[][] dp,int m,int n,int i,int j){
     //if(j<0 || j>=n) return Integer.MAX_VALUE;

      if(i==m-1){
        return grid[i][j];
      }
       if(dp[i][j]!=Integer.MIN_VALUE){
            return dp[i][j];
        }
      int left=Integer.MAX_VALUE;
      int right=Integer.MAX_VALUE;
      int down=Integer.MAX_VALUE;
      if(j>0)left=fun(grid,dp,m,n,i+1,j-1);
      down=fun(grid,dp,m,n,i+1,j);
      if(j<n-1)right=fun(grid,dp,m,n,i+1,j+1);
      return dp[i][j]=grid[i][j]+Math.min(left,Math.min(down,right));
    }
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=Integer.MIN_VALUE;
            }
        }
        int ans=Integer.MAX_VALUE;
        for(int j=0;j<n;j++){
       int a=fun(matrix,dp,m,n,0,j);
          ans=Math.min(a,ans);
        }
        return ans;
    }
}