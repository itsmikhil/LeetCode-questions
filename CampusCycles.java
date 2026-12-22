import java.util.* ;
import java.io.*; 
import java.util.ArrayList;

// store all possi pairs in a pq 
// and do sorting based on given criteria
// and then take vis array and mark students and cycles as vis
// this way shortest manhattan dis cycles are assigned to students

public class Solution 
{
	static class node{
		int dis,studentIdx,cycleIdx;
		node(int dis,int studentIdx,int cycleIdx){
			this.dis=dis;
			this.studentIdx=studentIdx;
			this.cycleIdx=cycleIdx;
		}
	}
	static int getDis(int x,int y,int u,int v){
		return Math.abs(x-u)+Math.abs(y-v);
	}
	public static ArrayList<Integer> allocateCycles(ArrayList<ArrayList<Integer>> students, ArrayList<ArrayList<Integer>> cycles)
	{
		PriorityQueue<node> q=new PriorityQueue<>((a,b)->{
			if(a.dis!=b.dis){
				return a.dis-b.dis;
			}
			if(a.studentIdx!=b.studentIdx){
				return a.studentIdx-b.studentIdx;
			}
			return a.cycleIdx-b.cycleIdx;
		});
		for(int i=0;i<students.size();i++){
			ArrayList<Integer> student=students.get(i);
			for(int j=0;j<cycles.size();j++){
				ArrayList<Integer> cycle=cycles.get(j);
				int dis=getDis(student.get(0),student.get(1),cycle.get(0),cycle.get(1));
				q.offer(new node(dis,i,j));
			}
		}

		boolean studentTaken[]=new boolean[students.size()];
		boolean cycleTaken[]=new boolean[cycles.size()];

		ArrayList<Integer> ans=new ArrayList<>();
		for(int i=0;i<students.size();i++){
			ans.add(0);
		}

		int count=0;
		while(count!=students.size()){
			node temp=q.poll();
			int studentIdx=temp.studentIdx;
			int cycleIdx=temp.cycleIdx;
			if(studentTaken[studentIdx]==true || cycleTaken[cycleIdx]==true ){
				continue;
			}
			studentTaken[studentIdx]=true;
			cycleTaken[cycleIdx]=true;
			ans.set(studentIdx,cycleIdx);
			count++;
		}
		return ans;

	}
}

