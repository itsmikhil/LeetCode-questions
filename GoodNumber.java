import java.util.*;
public class Solution {
	static int sumOfSquare(int n){
		int sum=0;
		while(n>0){
			int ld=n%10;
			n=n/10;
			sum+=(ld*ld);
		}
		return sum;
	}
	public static boolean isGoodNumber(int n) {
		// Cycle detection using HashSet
		if(n==1){
			return true;
		}
		HashSet<Integer> set=new HashSet<>();
		
		while(true){
			int currSum=sumOfSquare(n);
			if(currSum==1){
				return true;
			}
			if(set.contains(currSum)){
				return false;
			}
			set.add(currSum);
			n=currSum;
		}
		// return false;
	}
}