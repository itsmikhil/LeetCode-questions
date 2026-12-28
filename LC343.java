class Solution {
    int helper(int n,int dp[]){
        if(n<=2){
            return 1;
        }

        if(dp[n]!=-1) return dp[n];

        int ans=0;

        for(int cut=1;cut<n;cut++){

            // Either keep the remaining part as it is
            // or break it further and take the maximum
            int remaining=Math.max(n-cut,helper(n-cut,dp));

            ans=Math.max(ans,cut*remaining);
        }

        return dp[n]=ans;
    }

    public int integerBreak(int n) {
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(n,dp);
    }
}