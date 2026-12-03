class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int n=nums.size();
        int[][] dp=new int[n+1][target+1];

        for(int []row:dp){
            Arrays.fill(row,-1);
        }
        for(int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }

        for(int i=1;i<n+1;i++){
            for(int j=1; j<target+1;j++){
             int pick=-1;
        
           if(nums.get(i-1)<=j){

           int res = dp[i-1][j-nums.get(i-1)];
           if(res!=-1){
            pick=1+res;
           }
        }
       
        int skip= dp[i-1][j];
        

        dp[i][j]=Math.max(pick,skip);

        

            }
        }

       // return helper(n,nums,target,dp);

        return dp[n][target];
    }
    public int helper(int n,List<Integer> nums,int target,int[][]dp){
        if(target==0) return 0;
        if(n==0) return -1;

        if(dp[n][target]!=-1) return dp[n][target];

        int pick=-1;
        
        if(nums.get(n-1)<=target){

           int res=helper(n-1,nums,target-nums.get(n-1),dp);
           if(res!=-1){
            pick=1+res;
           }
        }
       
        int skip= helper(n-1,nums,target,dp);
        

        dp[n][target]=Math.max(pick,skip);

        return dp[n][target];

    }
}