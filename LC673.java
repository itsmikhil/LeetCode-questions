
class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;

        int dp[]=new int[n];
        Arrays.fill(dp,1);

        // count[i] = Number of LIS ending at index i
        // Initially every element itself is a LIS of length 1
        int count[]=new int[n];
        Arrays.fill(count,1);

        int max=1;

        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    // Found a longer sequence through j.
                    // The previous sequences are no longer the longest ones,
                    // so replace their count with the number of ways through j.
                    if(dp[i]<dp[j]+1){
                        dp[i]=dp[j]+1;
                        count[i]=count[j];

                        // Found another sequence of the same longest length.
                        // Add these new ways to the existing count.
                        // Add count[j] because every longest sequence ending at j
                        // can be extended by nums[i], giving us a new sequence
                        // of the same longest length ending at i.
                    }else if(dp[i]==dp[j]+1){
                        count[i]+=count[j];
                    }
                }
            }
            max=Math.max(max,dp[i]);
        }
        
        // jin jin ki seq len maxLen se equal hai unka count add karo
        int ans=0;
        for(int i=0;i<n;i++){
            if(dp[i]==max){
                ans+=count[i];
            }
        }

        return ans;
    }
}
