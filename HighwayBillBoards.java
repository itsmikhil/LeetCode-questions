import java.util.* ;
import java.io.*; 
 
public class Solution {
	static int helper(int billboards[],int revenue[],int currIdx,int prevIdx,int x,int dp[][]){
		if(currIdx>=billboards.length){
			return 0;
		}
		if(prevIdx==-1){
			int take=revenue[currIdx] + helper(billboards,revenue,currIdx+1,currIdx,x,dp);
			int notTake=helper(billboards,revenue,currIdx+1,prevIdx,x,dp);
			return dp[currIdx][prevIdx+1]=Math.max(take,notTake);
		}
		int take=Integer.MIN_VALUE;
		if(billboards[currIdx]-billboards[prevIdx]>x){
			take=revenue[currIdx] + helper(billboards,revenue,currIdx+1,currIdx,x,dp);
		}
		int notTake=helper(billboards,revenue,currIdx+1,prevIdx,x,dp);
		return dp[currIdx][prevIdx+1]=Math.max(take,notTake);
	}

	public static int highwayBillboard(int[] billboards, int[] revenue, int m, int x) {
	 	int n=billboards.length;
		int dp[][]=new int[n][n+1];
		return helper(billboards,revenue,0,-1,x,dp);
	}

}
