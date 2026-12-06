class Solution {

    int fun(int i, int j, int n, List<List<Integer>> list, int[][] dp) {

        if (i == n - 1) {
            return list.get(i).get(j);
        }

        if (dp[i][j] != Integer.MAX_VALUE) {
            return dp[i][j];
        }

        int left = fun(i + 1, j, n, list, dp);
        int right = fun(i + 1, j + 1, n, list, dp);

        dp[i][j] = list.get(i).get(j) + Math.min(left, right);

        return dp[i][j];
    }

    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size();
        int[][] dp = new int[n][n];
         for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
              dp[i][j]=Integer.MAX_VALUE;
            }
         }
        return fun(0, 0, n, triangle, dp);
    }
}