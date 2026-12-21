import java.util.* ;
import java.io.*; 
public class Solution {
   
   	public static boolean isStrobogrammatic(String n){
    	int i=0;
		int j=n.length()-1;
		while(i<=j){
			char ch1=n.charAt(i);
			char ch2=n.charAt(j);
			if(ch1=='8' && ch2=='8'){
				i++;
				j--;
				continue;
			}else if((ch1=='6' && ch2=='9') || (ch1=='9' && ch2=='6')){
				i++;
				j--;
				continue;
			}else if(ch1=='0' && ch2=='0'){
				i++;
				j--;
				continue;
			}else if(ch1=='1' && ch2=='1'){
				i++;
				j--;
				continue;	
			}else{
				return false;
			}
		}
		return true;
    }

}