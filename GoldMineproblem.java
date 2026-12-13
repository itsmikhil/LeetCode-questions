import java.util.*;
public class Solution {
    static boolean isValid(int i,int j,int n,int m){
        return i>=0 && j>=0 && i<n && j<m;
    }

    static int helper(int mine[][],int i,int j,int dp[][]){
        if((j==mine[0].length-1)){
            return mine[i][j];
        }
        if(dp[i][j]!=Integer.MIN_VALUE){
            return dp[i][j];
        }
        int dirs[][]={{0,1},{-1,1},{1,1}};
        int max=Integer.MIN_VALUE;
        for(int dir[]:dirs){
            int nx=i+dir[0];
            int ny=j+dir[1];
            if(isValid(nx,ny,mine.length,mine[0].length)){
                int ans=mine[i][j]+helper(mine,nx,ny,dp);
                max=Math.max(ans,max);
            }
        }
        return dp[i][j]=max;
    }

    public static int maxGoldCollected(int[][] mine, int n, int m) {
        int dp[][]=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],Integer.MIN_VALUE);
        }
       int max=Integer.MIN_VALUE;
       for(int i=0;i<n;i++){
           max=Math.max(max,helper(mine,i,0,dp));
       }
       return max;
    }
}

