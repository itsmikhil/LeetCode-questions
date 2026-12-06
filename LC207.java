class Solution {

    // Directed graph 
    // vis + pathVis Array backtracking
    // pathVis is needed for cases like
    // 1->2\
    //      ->3->4
    // 5->6/
    // yaha pe cycle nhi hai
    // but agar hum sirf vis ke basis pe karenge cycle detect
    // toh ans wrong aayega
    
    boolean dfs(int v,ArrayList<ArrayList<Integer>> adj,boolean vis[],boolean pathVis[]){
        vis[v]=true;
        pathVis[v]=true;
        for(int neigh:adj.get(v)){
            if(vis[neigh]==false){
                boolean ans=dfs(neigh,adj,vis,pathVis);
                if(ans==false){
                    return false;
                }
            }else if(vis[neigh]==true && pathVis[neigh]==true){
                return false;
            }
        }
        // backtrack
        pathVis[v]=false;
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int edge[]:prerequisites){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
        }
        boolean vis[]=new boolean[numCourses];
        boolean pathVis[]=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(vis[i]==false){
                boolean ans=dfs(i,adj,vis,pathVis);
                if(ans==false){
                    return false;
                }
            }
        }
        return true;
    }
}