
class Solution {
    int helper(int n){
        int sum=0;
        while(n!=0){
            int ld=n%10;
            n/=10;
            sum+=ld;
        }
        return sum;
    }
    
    public long countPairs(int[] nums, int d) {
        long ans=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> sum=new ArrayList<>();

        // Precompute digit sum of every element
        for(int num:nums){
            sum.add(helper(num));
        }

        // Start from index d because we need a gap of at least d
        for(int i=d;i<nums.length;i++){

            // Add the newly eligible previous index (i-d) to the map
            // Map stores frequency of digit sums of eligible indices
            if(i-d>=0){
                map.put(sum.get(i-d),map.getOrDefault(sum.get(i-d),0)+1);
            }

            // Count all previous eligible indices having the same digit sum
            ans+=map.getOrDefault(sum.get(i),0);
        }

        return ans;
    }
}
