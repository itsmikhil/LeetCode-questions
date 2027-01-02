import java.util.* ;
import java.io.*; 
public class Solution {
    public static int maximumSwap(int n){

        // amazing solution
        // brute  force is n2
        // optimal 
        // find the rightlargest digit in number
        // and then swap it 
        
        int temp=n;
        ArrayList<Integer> list=new ArrayList<>();
        while(temp>0){
            int ld=temp%10;
            temp/=10;
            list.add(ld);
        }

        int rightLargest[]=new int[list.size()];
        rightLargest[0]=0;
        for(int i=1;i<list.size();i++){
            if(list.get(rightLargest[i-1])>list.get(i)){
                rightLargest[i]=rightLargest[i-1];
            }else{
                rightLargest[i]=i;
            }
        }

        for(int i=list.size()-1;i>0;i--){
            if(rightLargest[i]!=i){
                int swapIdx=rightLargest[i];
                int tempNum=list.get(swapIdx);
                list.set(swapIdx,list.get(i));
                list.set(i,tempNum);
                break;
            }
        }

        int ans=0;
        for(int i=list.size()-1;i>=0;i--){
            ans=(ans*10)+list.get(i);
        }

        return ans;


    }
}