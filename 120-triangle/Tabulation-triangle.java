class Solution {

    int fun(int i, int j, int n, List<List<Integer>> list, int[][] dp) {
       for(int i=0;i<n;i++){
        dp[n-1][i]=list.get(n-1).get(i);
       }

        for(int i=n-2;i>=0;i++){
            for(int j=i;j>=0;j++){
                int left=dp[i+1][j]
                int right=dp[i+1][j+1];
             dp[i][j] = list.get(i).get(j) + Math.min(left, right);
            }
        }
        return dp[0][0];
    }

    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size();
        int[][] dp = new int[n][n];
        return fun(0, 0, n, triangle, dp);
    }
}
