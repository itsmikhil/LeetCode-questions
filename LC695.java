class Solution {
    // o(v+e)
    // o(v)
    // agar bfs use karenge ko vis mark karne ke liye queue use karenge thats it
    int dfs(int u,int v,int grid[][],boolean vis[][]){
        vis[u][v]=true;
        int dirs[][]={{-1,0},{0,-1},{0,1},{1,0}};
        int count=1;
        for(int dir[]:dirs){
            int nu=u+dir[0];
            int nv=v+dir[1];
            if(nu>=0 && nu<grid.length && nv>=0 && nv<grid[0].length && grid[nu][nv]==1 && vis[nu][nv]==false){
                count+=dfs(nu,nv,grid,vis);
            }
        }
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1 && vis[i][j]==false){
                    int currArea=dfs(i,j,grid,vis);
                    maxArea=Math.max(maxArea,currArea);
                }
            }
        }
        return maxArea;
    }
}
class Solution {
    // o(v+e)
    // o(v)
    class pair{
        int i,j;
        pair(int i,int j){
            this.i=i;
            this.j=j;
        }
    }
    int bfs(int u,int v,int grid[][],boolean vis[][]){
        int dirs[][]={{-1,0},{0,-1},{0,1},{1,0}};
        int count=1;
        Queue<pair> q =new LinkedList<>();
        q.add(new pair(u,v));
        vis[u][v]=true;
        while(!q.isEmpty()){
            pair temp=q.poll();
            for(int dir[]:dirs){
                int nu=temp.i+dir[0];
                int nv=temp.j+dir[1];
                if(nu>=0 && nu<grid.length && nv>=0 && nv<grid[0].length && grid[nu][nv]==1 && vis[nu][nv]==false){
                    vis[nu][nv]=true;
                    q.offer(new pair(nu,nv));
                    count++;
                }
            }
        }
        return count;
        
    }
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1 && vis[i][j]==false){
                    int currArea=bfs(i,j,grid,vis);
                    maxArea=Math.max(maxArea,currArea);
                }
            }
        }
        return maxArea;
    }
}