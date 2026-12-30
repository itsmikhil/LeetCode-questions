class Solution {
    // simple
    // wahi "forward partitioninig"
    // O(n2)

    int helper(int arr[],int k,int idx,int dp[]){
        if(idx==arr.length){
            return 0;
        }

        if(dp[idx]!=-1) return dp[idx];

        int len=0;
        int largest=Integer.MIN_VALUE;
        int maxSum=Integer.MIN_VALUE;

        for(int i=idx;i<Math.min(arr.length,idx+k);i++){
            len++;
            largest=Math.max(largest,arr[i]);
            int sumWithCurrPartition=(len*largest)+helper(arr,k,i+1,dp);
            maxSum=Math.max(maxSum,sumWithCurrPartition);
        }

        return dp[idx]=maxSum;
    }

    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        return helper(arr,k,0,dp);
    }
}

class Solution {
    // simple
    // wahi "forward partitioninig"
    // O(n2)
    
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        int dp[]=new int[n+1];

        dp[n]=0;

        for(int idx=n-1;idx>=0;idx--){
            int len=0;
            int largest=Integer.MIN_VALUE;
            int maxSum=Integer.MIN_VALUE;
            for(int i=idx;i<Math.min(n,idx+k);i++){
                len++;
                largest=Math.max(largest,arr[i]);
                int sumWithCurrPartition=(len*largest)+dp[i+1];
                maxSum=Math.max(maxSum,sumWithCurrPartition);
            }
            dp[idx]=maxSum;
        }

        return dp[0];
    }
}