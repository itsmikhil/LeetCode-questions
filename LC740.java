class Solution {
    // find all the unique els and their freq
    // and then apply simple take-notTake dp 
    // similar to house robber because 
    // if we take curr El then we dont have to take curr-1 && curr+1

    // MISTAKES Mentioned below

    int helper(ArrayList<Integer> nums,HashMap<Integer,Integer> map,int idx,int dp[]){
        if(idx>=nums.size()){
            return 0;
        }

        if(dp[idx]!=-1){
            return dp[idx];
        }

        int take=0;
        int currEl=nums.get(idx);

        // If we take currEl, then we cannot take currEl+1.
        // So check if the next element is currEl+1.
        // If yes, skip it and move to idx+2.
        // Otherwise, we can directly move to idx+1.
        int next=idx+1;
        if(next<nums.size() && nums.get(next)==currEl+1){
            next++;
        }

        take=currEl*map.get(currEl) + helper(nums,map,next,dp);

        // If we don't take currEl, we can simply move to the next index.
        int notTake=helper(nums,map,idx+1,dp);

        return dp[idx]=Math.max(take,notTake);
    }

    public int deleteAndEarn(int[] nums) {
        int n=nums.length;

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        ArrayList<Integer> uniqueEls=new ArrayList<>(map.keySet());

        // IMPORTANT MISTAKE:
        // Initially, I forgot to sort uniqueEls.
        // Mai bass prev El se clash check kar raha tha 
        // but what if kisi aur el se clash ho
        // isliye sorted AL is necessary.
        // Sorting also helps us identify currEl+1 easily.
        Collections.sort(uniqueEls);

        // MLE ISSUE:
        // Initially, I used dp[n][n+1] because my state had
        // both idx and prevIdx.
        // This required O(n^2) space and caused MLE.
        //
        // OPTIMIZATION:
        // We don't need prevIdx anymore.
        // Since uniqueEls is sorted, if we take currEl,
        // we only need to check whether the NEXT element is currEl+1.
        // If yes, skip it; otherwise, move normally.
        // Hence, idx alone is enough to define our DP state.
        // Now we use a 1D dp array, reducing space from O(n^2) to O(n).

        int m=uniqueEls.size();
        int dp[]=new int[m];
        Arrays.fill(dp,-1);

        return helper(uniqueEls,map,0,dp);
    }
}