class Solution {
    boolean fun(int[] arr,int ind,int target,int[][] dp){
        if(target==0){
            return true;
        }  
        if(ind==0){
            return arr[0]==target;
        }
        if(dp[ind][target]!=-1){
            return dp[ind][target]==1;
        }
        boolean take=false;
        if(arr[ind]<=target){
         take=fun(arr,ind-1,target-arr[ind],dp);
        }
        boolean not_take=fun(arr,ind-1,target,dp);
        dp[ind][target]=(take||not_take)?1:0;
        return dp[ind][target]==1;
    }
    public boolean canPartition(int[] nums) {
        int target=0;
        for(int i=0;i<nums.length;i++){
            target+=nums[i];
        }
        if(target%2!=0){
            return false;
        }
        int[][] dp=new int[nums.length][target/2+1];
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<target/2+1;j++){
                dp[i][j]=-1;
            }
        } 
        return fun(nums,nums.length-1,target/2,dp);
    }
}