class Solution {
    int helper(int arr[],int currIdx,int dp[]){
        if(currIdx>=arr.length){
            return 0;
        }
        if(dp[currIdx]!=-1){
            return dp[currIdx];
        }
        int take=arr[currIdx]+helper(arr,currIdx+2,dp);
        int notTake=helper(arr,currIdx+1,dp);
        return dp[currIdx]=Math.max(take,notTake);
    }
    public int findMaxSum(int arr[]) {
        int dp[]=new int[arr.length];
        Arrays.fill(dp,-1);
        return helper(arr,0,dp);
    }
}

class Solution {
    public int findMaxSum(int arr[]) {
        int dp[]=new int[arr.length];
        dp[0]=arr[0];
        dp[1]=Math.max(arr[0],arr[1]);
        for(int i=2;i<arr.length;i++){
            int take=arr[i]+dp[i-2];
            int notTake=dp[i-1];
            dp[i]=Math.max(take,notTake);
        }
        return dp[arr.length-1];
    }
}