import java.util.* ;
import java.io.*; 
/*************************************************************************
		't' is the time at which the meeting ends.
		'start' is a vector denoting the start time of the ith presentation.
		'end' is a vector denoting the end time of the ith presentation.
		'k' is the maximum number of presentations that can be rescheduled.
*************************************************************************/

import java.util.*;

public class Solution {
	public static int maxInterval(int t, ArrayList<Integer> start, ArrayList<Integer> end, int k) {
		ArrayList<Integer> gap=new ArrayList<>();
		int Start=0;
		for(int i=0;i<start.size();i++){
			gap.add(start.get(i)-Start);
			Start=end.get(i);
		}
		gap.add(t-Start);
		k=k+1;
		int max=Integer.MIN_VALUE;
		int sum=0;
		for(int i=0;i<gap.size();i++){
			sum+=gap.get(i);
			if(i>=k){
				sum-=gap.get(i-k);
			}
			max=Math.max(max,sum);
		}
		return max;
	}
}