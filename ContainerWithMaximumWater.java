import java.util.* ;
import java.io.*; 
public class Solution {
	public static int maxAreaContainer(ArrayList<Integer> arr) {
		int n=arr.size();
		int left=0;
		int right=n-1;
		int maxArea=0;
		while(left<right){
			int currArea=Math.min(arr.get(left),arr.get(right))*(right-left);
			maxArea=Math.max(currArea,maxArea);
			if(arr.get(left)<arr.get(right)){
				left++;
			}else{
				right--;
			}
		}
		return maxArea;
	}
}