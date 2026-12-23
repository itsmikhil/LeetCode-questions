class Solution {
    // Works only when all Els are POSITIVE

    // INTUITION:
    // We need to divide stones into two sets such that their
    // final remaining weight (absolute difference) is minimum.
    //
    // Think of it as partitioning all stones into two subsets:
    // S1 = sum of first subset
    // S2 = sum of second subset
    //
    // Since every stone belongs to one of these two subsets:
    // S1 + S2 = totalSum
    //
    // We need to minimize |S1-S2|.
    //
    // S2 = totalSum-S1
    // Difference = |s1-s2|
    //
    // To minimize the difference, we want S1 and S2
    // to be as close as possible.
    //
    // Therefore, we only need to find the largest achievable
    // subset sum <= totalSum/2.
    //
    // That's why our DP's second dimension is halfSum+1
    // instead of totalSum+1.
    
    // WHY TABULATION AND NOT MEMOIZATION?
    //
    // Memoization can also solve this problem. It is NOT incorrect.
    //
    // But in memoization, we calculate only those states which are visited
    // during recursion. So, many DP cells can remain unvisited (-1).
    //
    // Here, we want to check ALL possible subset sums from 0 to halfSum
    // and find the one which gives the minimum difference.
    //
    // With memoization, we would have to call our helper separately
    // for every target sum from 0 to halfSum and check whether it is possible.
    //
    // Tabulation is easier here because it calculates all possible
    // subset sums in one go. After that, we can directly scan dp[0]
    // and find the minimum difference.
    //
    // Hence, we prefer tabulation for this question.
    public int lastStoneWeightII(int[] stones) {
        int totalSum=0;
        for(int el:stones){
            totalSum+=el;
        }

        int n=stones.length;
        int halfSum=totalSum/2;

        boolean dp[][]=new boolean[n+1][halfSum+1];

        // If we have exhausted all elements, we cannot form any positive sum
        for(int i=1;i<=halfSum;i++){
            dp[n][i]=false;
        }

        // We can always form sum 0 by not selecting any element
        for(int i=0;i<=n;i++){
            dp[i][0]=true;
        }

        // dp[i][j] represents whether we can form sum j
        // using elements from index i to n-1.

        for(int i=n-1;i>=0;i--){
            for(int j=1;j<=halfSum;j++){

                // Either take the current element or skip it

                // Take the current element
                boolean take=false;
                if(j-stones[i]>=0){
                    take=dp[i+1][j-stones[i]];
                }

                // Don't take the current element
                boolean notTake=dp[i+1][j];

                dp[i][j]=take || notTake;
            }
        }

        // Find the minimum difference among all achievable subset sums
        int minDiff=Integer.MAX_VALUE;

        for(int i=0;i<=halfSum;i++){
            if(dp[0][i]){
                int sum1=i;
                int sum2=totalSum-i;

                minDiff=Math.min(Math.abs(sum1-sum2),minDiff);
            }
        }

        return minDiff;
    }
}