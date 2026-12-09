class Solution {
    int fun(int[][] grid,int[][][] dp,int i,int j1,int j2 ){
        int n = grid.length;
        int m = grid[0].length;
        if (j1 < 0 || j1 >= m || j2 < 0 || j2 >= m) {
            return Integer.MIN_VALUE;
        }

        if(i==grid.length-1){
           if(j1==j2){ return grid[i][j1];
           }
           else{
            return grid[i][j1]+grid[i][j2];
           }
        } 
        if(dp[i][j1][j2]!=-1){
            return dp[i][j1][j2];
        }
           int maxi=0;
           int[] dig={-1,0,1};
           for(int d1=0;d1<3;d1++){
            for(int d2=0;d2<3;d2++){
                int value;

                if (j1 == j2) {
                    value = grid[i][j1];
                } else {
                    value = grid[i][j1] + grid[i][j2];
                }

                value += fun(grid,dp, i + 1,
                             j1 + dig[d1],
                             j2 + dig[d2]);

                maxi = Math.max(maxi, value);
            }
           }
           return dp[i][j1][j2]=maxi;
        }
    public int cherryPickup(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
         int[][][] dp = new int[m][n][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return fun(grid,dp,0,0,n-1);
    }
}