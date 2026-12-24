import java.util.* ;
import java.io.*; 
public class Solution {

	static boolean isValid(char ch){
		if(ch>='a' && ch<='z'){
			return true;
		}else if(ch>='A' && ch<='Z'){
			return true;
		}else if(ch>='0' && ch<='9'){
			return true;
		}
		return false;
	}

	public static boolean checkPalindrome(String s) {
	
		s=s.trim().toLowerCase();
		// triming might change length so 
		// store pointer values after that only
	    int i=0;
		int j=s.length()-1;
		while(i<j){
			while(i<j && !isValid(s.charAt(i))){
				i++;
			}
			while(i<j && !isValid(s.charAt(j))){
				j--;
			}
			if(s.charAt(i)!=s.charAt(j)){
				// System.out.printf("%d %d\n",i,j);
				return false;
			}
			i++;
			j--;
		}
		return true;
	 
	}
}