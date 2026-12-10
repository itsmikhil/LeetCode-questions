class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();

        // Store element -> index
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        // Perform operations one by one
        for(int op[]:operations){
            int old=op[0];
            int newVal=op[1];

            int idx=map.get(old);

            nums[idx]=newVal;

            map.remove(old);
            map.put(newVal,idx);
        }

        return nums;
    }
}