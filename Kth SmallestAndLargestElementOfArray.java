import java.util.*;


public class Solution {
	public static ArrayList<Integer> kthSmallLarge(ArrayList<Integer> arr, int n, int k) {
		ArrayList<Integer> ans=new ArrayList<>();
		PriorityQueue<Integer> q=new PriorityQueue<>((a,b)->{
			return b-a;
		});
		for(int el:arr){
			q.add(el);
			if(q.size()>k){
				q.poll();
			}
		}
		ans.add(q.poll());
		q=new PriorityQueue<>();
		for(int el:arr){
			q.add(el);
			if(q.size()>k){
				q.poll();
			}
		}
		ans.add(q.poll());

		return ans;
	}
}
