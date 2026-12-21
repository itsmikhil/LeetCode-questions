class Solution {
    // Simple 
    // "Try All Cases"
    // Memoization
    // tc=O(n2)
    // sc=O(n2)
    int helper(int matrix[][],int i,int j,int dp[][]){
        
        if(i==matrix.length){
            return 0;
        }

        if(j>=matrix[0].length || j<0){
            return (int)1e9;
        }

        // stored minValue istead of -1 because 
        // mat contains neg values as well so -1 bhi store ho sakta hai
        if(dp[i][j]!=Integer.MIN_VALUE) return dp[i][j];

        int bottomLeft=matrix[i][j]+helper(matrix,i+1,j-1,dp);
        int bottom=matrix[i][j]+helper(matrix,i+1,j,dp);
        int bottomRight=matrix[i][j]+helper(matrix,i+1,j+1,dp);

        return dp[i][j]=Math.min(Math.min(bottomLeft,bottom),bottomRight);
    }
    public int minFallingPathSum(int[][] matrix) {
        int dp[][]=new int[matrix.length][matrix[0].length];

        // stored minValue istead of -1 because 
        // mat contains neg values as well so -1 bhi store ho sakta hai
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],Integer.MIN_VALUE);
        }

        for(int j=0;j<matrix[0].length;j++){
            helper(matrix,0,j,dp);
        }

        int min=Integer.MAX_VALUE;
        for(int j=0;j<dp[0].length;j++){
            min=Math.min(dp[0][j],min);
        }

        return min;
    }
}

class Solution {
    // Tabulation
    // tc=O(n2)
    // sc=O(n2)
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int dp[][]=new int[n][m];

        // last row mai values hogi woh same as matrix hogi
        // fir uske he basis for bottom up perform hoga
        for(int j=0;j<dp[0].length;j++){
            dp[n-1][j]=matrix[n-1][j];
        }

        for(int i=n-2;i>=0;i--){
            for(int j=m-1;j>=0;j--){

                int bottomLeft=(int)1e9;
                int bottom=(int)1e9;
                int bottomRight=(int)1e9;

                if(j-1>=0){
                    bottomLeft=matrix[i][j]+dp[i+1][j-1];
                }

                bottom=matrix[i][j]+dp[i+1][j];

                if(j+1<m){
                    bottomRight=matrix[i][j]+dp[i+1][j+1];
                }

                dp[i][j]=Math.min(Math.min(bottomLeft,bottom),bottomRight);
            }
        }
        
        int min=Integer.MAX_VALUE;
        for(int j=0;j<dp[0].length;j++){
            min=Math.min(dp[0][j],min);
        }

        return min;
    }
}
class Solution {
    // Space op
    // tc=O(n2)
    // sc=O(n)
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int prevRow[]=new int[m];

        // last row mai values hogi woh same as matrix hogi
        // fir uske he basis for bottom up perform hoga
        for(int j=0;j<prevRow.length;j++){
            prevRow[j]=matrix[n-1][j];
        }

        for(int i=n-2;i>=0;i--){
            int currRow[]=new int[m];
            for(int j=m-1;j>=0;j--){

                int bottomLeft=(int)1e9;
                int bottom=(int)1e9;
                int bottomRight=(int)1e9;

                if(j-1>=0){
                    bottomLeft=matrix[i][j]+prevRow[j-1];
                }

                bottom=matrix[i][j]+prevRow[j];

                if(j+1<m){
                    bottomRight=matrix[i][j]+prevRow[j+1];
                }

                currRow[j]=Math.min(Math.min(bottomLeft,bottom),bottomRight);
            }
            prevRow=currRow;
        }

        int min=Integer.MAX_VALUE;
        for(int j=0;j<prevRow.length;j++){
            min=Math.min(prevRow[j],min);
        }

        return min;
    }
}