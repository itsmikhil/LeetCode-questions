// simple hai
// top left point will be point from where we start traversal
// bottom right point will be the point whose i and j will be max

class Solution {
    void dfs(int i,int j,int land[][],boolean vis[][],int maxCor[]){
        vis[i][j]=true;

        maxCor[0]=Math.max(maxCor[0],i);
        maxCor[1]=Math.max(maxCor[1],j);

        int dirs[][]={{-1,0},{0,1},{1,0},{0,-1}};

        for(int dir[]:dirs){
            int nx=i+dir[0];
            int ny=j+dir[1];

            if(nx>=0 && ny>=0 && nx<land.length && ny<land[0].length 
                && vis[nx][ny]==false && land[nx][ny]==1){
                dfs(nx,ny,land,vis,maxCor);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        boolean vis[][]=new boolean[land.length][land[0].length];
        ArrayList<int[]> ans=new ArrayList<>();

        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1 && vis[i][j]==false){

                    int maxCor[]={i,j};

                    dfs(i,j,land,vis,maxCor);

                    ans.add(new int[]{i,j,maxCor[0],maxCor[1]});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
