class Solution {
    public int minimumAverageDifference(int[] nums) {
        long suffixSum=0;
        long prefixSum=0;
        int n=nums.length;

        for(int el:nums){
            suffixSum+=el;
        }

        long minDiff=Long.MAX_VALUE;
        int minDiffIdx=-1;

        for(int i=0;i<n;i++){
            prefixSum+=nums[i];
            suffixSum-=nums[i];

            long prefixAvg=prefixSum/(i+1);
            long suffixAvg=(i==n-1)?0:suffixSum/(n-i-1);

            long currDiff=Math.abs(prefixAvg-suffixAvg);

            if(minDiff>currDiff){
                minDiff=currDiff;
                minDiffIdx=i;
            }
        }

        return minDiffIdx;
    }
}