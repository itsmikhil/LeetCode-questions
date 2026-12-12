class Solution {
    public long maxProduct(int[] nums) {
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int num:nums){
            num=Math.abs(num);
            if(num>largest){
                secondLargest=largest;
                largest=num;
            }else if(num>secondLargest){
                secondLargest=num;
            }
        }
        long num=100000;
        return num*largest*secondLargest;
    }
}