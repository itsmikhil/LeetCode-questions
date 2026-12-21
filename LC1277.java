class Solution {

    // dp[i][j] represents the maximum size of a square
    // whose TOP-LEFT corner is at (i,j).

    // If dp[i][j] = 3, it means we can form:
    // 1 square of size 1x1
    // 1 square of size 2x2
    // 1 square of size 3x3
    //
    // So, this cell contributes 3 squares in total.

    int helper(int matrix[][],int i,int j,int dp[][]){

        // If we go outside the matrix, no square can be formed.
        if(i<0 || j<0 || i>=matrix.length || j>=matrix[0].length){
            return 0;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        // We can form a square only if the current cell is 1.
        if(matrix[i][j]==1){

            int right=helper(matrix,i,j+1,dp);
            int diagonal=helper(matrix,i+1,j+1,dp);
            int down=helper(matrix,i+1,j,dp);

            // The minimum of these three decides how much
            // we can extend our current square.
            // +1 because the current cell is also included.
            int currPossible=1+Math.min(Math.min(right,diagonal),down);

            return dp[i][j]=currPossible;
        }

        // If current cell is 0, no square can start here.
        return dp[i][j]=0;
    }

    public int countSquares(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        int dp[][]=new int[n][m];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        int total=0;

        // Try every cell as the top-left corner of a square.
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                int curr=helper(matrix,i,j,dp);

                // If dp[i][j] = 3, this cell contributes
                // 3 squares: 1x1, 2x2 and 3x3.
                //
                // Add all possible squares starting from this cell.
                total+=curr;
            }
        }

        return total;
    }
}