import java.util.* ;
import java.io.*; 
public class Solution {
    public static int[] rearrangeArray(int[] A, int m) {
        Integer nums[]=new Integer[A.length];
        for(int i=0;i<A.length;i++){
            nums[i]=A[i];
        }
        Arrays.sort(nums,(a,b)->{
            if(Math.abs(a-m)!=Math.abs(b-m)){
                return Integer.compare(Math.abs(a-m),Math.abs(b-m));
            }
            return 0;
        });
        for(int i=0;i<A.length;i++){
            A[i]=nums[i];
        }

        return A;
    }
}