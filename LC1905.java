
class Solution {
    
    // Normal island counting wala DFS lagao grid2 par.
    // But har step mai check karo ki iss island ka element
    // grid1 mai bhi land (1) marked hai ya nahi.
    // Agar nahi hai toh iss poore island ko invalid mark kardo.
    // Bas itna hi.

    // Mai pehle overlapping wale lands mark karne wala tha,
    // fir grid2 par DFS lagane wala tha.
    // But woh galat hai kyuki usse ek island chhote-chhote
    // components mai break ho jayega, jo ki galat hai.

    // Question ke according agar grid2 ke island ka
    // ek bhi element grid1 mai land marked nahi hai,
    // toh grid2 ka poora island invalid hona chahiye.
    
    // Isliye DFS ke time valid[] use karenge.
    // Agar ek bhi mismatch mila toh valid[0] = false.
    // But DFS continue karna hai taaki poora island visited ho jaye.
    // DFS complete hone ke baad valid[0] true hai toh count++.

    void dfs(int i, int j, int grid1[][], int grid2[][], boolean vis[][], boolean valid[]) {

        vis[i][j] = true;

        // If even one cell of grid2 island is not land in grid1,
        // the entire island is invalid.
        if(grid1[i][j] == 0) {
            valid[0] = false;
        }

        int dirs[][] = {{1,0},{0,1},{-1,0},{0,-1}};

        for(int dir[] : dirs) {

            int nx = i + dir[0];
            int ny = j + dir[1];

            if(nx >= 0 && ny >= 0 && nx < grid2.length && ny < grid2[0].length &&
               grid2[nx][ny] == 1 && vis[nx][ny] == false) {

                dfs(nx, ny, grid1, grid2, vis, valid);
            }
        }
    }

    public int countSubIslands(int[][] grid1, int[][] grid2) {

        boolean vis[][] = new boolean[grid2.length][grid2[0].length];

        int count = 0;

        for(int i = 0; i < grid2.length; i++) {
            for(int j = 0; j < grid2[0].length; j++) {

                if(grid2[i][j] == 1 && vis[i][j] == false) {

                    boolean valid[] = {true};

                    dfs(i, j, grid1, grid2, vis, valid);

                    if(valid[0]) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
