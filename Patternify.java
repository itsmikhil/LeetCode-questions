import java.util.* ;
import java.io.*; 

public class Solution {
	public static String[] printPatt(int n) {

		String ans[]=new String[n];
		int idx=0;
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<n;i++){
			sb.append("*");
		}
		for(int i=0;i<n;i++){
			ans[idx]=sb.toString().substring(i,n);
			idx++;
		}
		return ans;
	}

}
