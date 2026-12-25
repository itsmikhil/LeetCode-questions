
class Solution {

    // Algo for LIS 

    // INTUITION:
    //
    // Hume maximum length ka mountain banana hai
    // Mountain ke 2 parts honge:
    // 1. Increasing part
    // 2. Decreasing part
    //
    // Ab kisi bhi index i ko peak maan sakte hain
    //
    // Agar i meri peak hai toh:
    // - Mere LEFT me increasing subsequence honi chahiye
    // - Mere RIGHT me decreasing subsequence honi chahiye
    //
    // Isliye hum LIS do baar apply karte hain:
    //
    // 1. LIS from LEFT to RIGHT:
    //    Har index i par batayega ki i par end hone wali
    //    maximum increasing subsequence kitni badi hai
    //
    // 2. LDS from RIGHT to LEFT:
    //    Har index i par batayega ki i se start hone wali
    //    maximum decreasing subsequence kitni badi hai
    //
    // Ab dono arrays ko combine karenge
    // Har index ko peak maan kar maximum mountain length nikalenge

    // Increasing subsequence from LEFT to RIGHT
    static int[] lis(int nums[]){

        int n=nums.length;

        int dp[]=new int[n];
        Arrays.fill(dp,1);

        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j] && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }
            }
        }

        return dp;
    }

    // Decreasing subsequence from LEFT to RIGHT
    // Same as increasing subsequence from RIGHT to LEFT
    static int[] lds(int nums[]){
        
        int n=nums.length;

        int dp[]=new int[n];
        Arrays.fill(dp,1);

        for(int i=n-1;i>=0;i--){
            for(int j=n-1;j>i;j--){
                if(nums[i]>nums[j] && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }
            }
        }

        return dp;
    }

    public int minimumMountainRemovals(int[] nums) {

        int n=nums.length;

        int dp1[]=lis(nums);
        int dp2[]=lds(nums);

        int max=0;

        for(int i=1;i<n-1;i++){

            // LeetCode requires a STRICT mountain:
            // There must be at least one element on BOTH sides of the peak.
            //
            // dp1[i] > 1 -> At least one element before the peak
            // dp2[i] > 1 -> At least one element after the peak
            //
            // Purely increasing or purely decreasing is NOT a valid mountain
            // in this LeetCode problem.
            //
            // Note: Some other problems (e.g. certain GFG bitonic subsequence
            // variants) allow purely increasing or decreasing sequences.

            if(dp1[i]>1 && dp2[i]>1){

                // Both increasing and decreasing sequences
                // contain the peak element
                // So subtract 1 to avoid counting peak twice

                max=Math.max(max,dp1[i]+dp2[i]-1);
            }
        }

        // Minimum removals = Total elements - Maximum mountain length
        return n-max;
    }
}
