import java.util.* ;
import java.io.*; 
public class Solution
{

public static int closest3Sum(ArrayList<Integer> arr, int n, int target)
    {
        // good question 
        // didnt think of 3 sum
        // was thinking of recursion
        Collections.sort(arr);
        int ans=Integer.MIN_VALUE;
        int diff=Integer.MAX_VALUE;
        for(int idx=0;idx<arr.size()-2;idx++){
            int i=idx+1;
            int j=arr.size()-1;
            while(i<j){
                int sum=arr.get(idx)+arr.get(i)+arr.get(j);
                // 2nd condition is for when diff is same but sum is smaller
                if((Math.abs(sum-target)<diff) || (Math.abs(sum-target)==diff && sum<ans)){
                    ans=sum;
                    diff=Math.abs(sum-target);
                }
                if(sum<target){
                    i++;
                }else{
                    j--;
                }
            }
        }
        return ans;
    }
}
