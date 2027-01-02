import java.util.* ;
import java.io.*; 
public class Solution {


	// Edge exist if gcd(a,b)>1
	// bass yahi catch hai
	// ye cheej question mai  complex tareeke se likhi hai
	
	static int gcd(int a,int b){
		if(b==0){
			return a;
		}
		return gcd(b,a%b);
	}
	static int dfs(ArrayList<ArrayList<Integer>> adj,boolean vis[],int idx){
		vis[idx]=true;
		int count=1;
		for(int neigh:adj.get(idx)){
			if(vis[neigh]==false){
				count+=dfs(adj,vis,neigh);
			}
		}
		return count;
	}
	public static int largestComponentSize(ArrayList<Integer> vertices, int n) {
		ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
		for(int i=0;i<n;i++){
			adj.add(new ArrayList<>());
		}
		for(int i=0;i<vertices.size();i++){
			for(int j=i+1;j<vertices.size();j++){
				if(gcd(vertices.get(i),vertices.get(j))>1){
					adj.get(i).add(j);
					adj.get(j).add(i);
				}
			}
		}
		boolean vis[]=new boolean[n];
		int maxCount=0;
		for(int i=0;i<n;i++){
			if(vis[i]==false){
				int count=dfs(adj,vis,i);
				maxCount=Math.max(count,maxCount);
			}
		}
		return maxCount;
	}
}

