import java.util.* ;
import java.io.*; 
import java.util.ArrayList;

public class Solution {
    static void helper(int n,int k,ArrayList<ArrayList<Integer>> ans,ArrayList<Integer> list,int currEl){
        if(n==0 && k==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(currEl>9){
            return;
        }
        if(n<0 || k<0){
            return;
        }
        // take
        list.add(currEl);
        helper(n-currEl,k-1,ans,list,currEl+1);
        list.remove(list.size()-1);

        // notTake
        helper(n,k,ans,list,currEl+1);
    }

    static ArrayList<ArrayList<Integer>> combinationSum3(int k, int n) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        boolean taken[]=new boolean[10];
        helper(n,k,ans,list,1);
        return ans;

    }
}