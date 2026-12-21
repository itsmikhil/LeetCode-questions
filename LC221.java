class Solution {
    // memoization
    // Note we find max Size of square and then we return side*side for area

    // We are trying to find the maximum size square
    // that can be formed by taking matrix[i][j] as its top-left corner.
    //
    // To extend a square, we need to check:
    // 1. Right
    // 2. Diagonal
    // 3. Down
    //
    // The minimum of these three decides how much
    // we can extend our current square.

    int helper(char matrix[][],int i,int j,int max[],int dp[][]){

        // If we go outside the matrix, no square can be formed.
        if(i<0 || j<0 || i>=matrix.length || j>=matrix[0].length){
            return 0;
        }

        // If we have already calculated the answer for this cell,
        // reuse it instead of calculating again.
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        // We can form a square only if the current cell is '1'.
        if(matrix[i][j]=='1'){

            int right=helper(matrix,i,j+1,max,dp);
            int diagonal=helper(matrix,i+1,j+1,max,dp);
            int down=helper(matrix,i+1,j,max,dp);

            // The smallest of the three directions limits our square.
            // +1 because the current cell is also included.
            int currPossible=1+Math.min(Math.min(right,diagonal),down);

            // Update the maximum square size found so far.
            max[0]=Math.max(max[0],currPossible);

            // Store the answer for this cell.
            return dp[i][j]=currPossible;

        }else{

            // If the current cell is '0', no square can be formed.
            return dp[i][j]=0;
        }
    }

    public int maximalSquare(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        int max[]=new int[1];
        max[0]=0;

        int dp[][]=new int[n][m];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        // Try every cell as the top-left corner of a square.
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                helper(matrix,i,j,max,dp);
            }
        }

        // max[0] stores the maximum SIDE LENGTH.
        // Return AREA = side * side.
        return max[0]*max[0];
    }
}