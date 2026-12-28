class Solution {
    // Simple try all cases
    int helper(int n,int dp[]){
        if(n==0){
            return 0;
        }
        if(dp[n]!=-1) return dp[n];
        int ans=Integer.MAX_VALUE;
        for(int i=1;i*i<=n;i++){
            int curr=1+helper(n-(i*i),dp);
            ans=Math.min(ans,curr);
        }
        return dp[n]=ans;
    }
    public int numSquares(int n) {
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(n,dp);
    }
}