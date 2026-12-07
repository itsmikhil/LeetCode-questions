import java.util.*;
public class Solution {
	public static void pushZerosAtEnd(ArrayList<Integer> arr)
	{
		int idx=0;
		while(idx<arr.size() && arr.get(idx)!=0){
			idx++;
		}
		for(int i=idx+1;i<arr.size();i++){
			if(arr.get(i)!=0){
				arr.set(idx,arr.get(i));
				idx++;
			}
		}
		for(int i=idx;i<arr.size();i++){
			arr.set(i,0);
		}
	}
}