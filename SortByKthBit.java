import java.util.*;
public class Solution {
    public static int[] sortArrayByKBit(int n, int k, int arr[]) {
        ArrayList<Integer> zero=new ArrayList<>();
        ArrayList<Integer> one=new ArrayList<>();
        int num = 1<<(k-1);
        for(int el:arr){
            if((el & num) ==0){
                zero.add(el);
            }else{
                one.add(el);
            }
        }
        int i=0;
        for(int el:zero){
            arr[i]=el;
            i++;
        }
        for(int el:one){
            arr[i]=el;
            i++;
        }
        return arr;

    }
}
