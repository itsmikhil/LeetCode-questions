class Solution {
    // dfs
    // agar bfs use karoge toh vis mark karenge using queue 
    // thats it
    // (O(V+E)
    // SC: o(V)-> aux stack
    void dfs(int v,ArrayList<ArrayList<Integer>> adj,boolean vis[]){
        vis[v]=true;
        for(int neigh:adj.get(v)){
            if(vis[neigh]==false){
                dfs(neigh,adj,vis);
            }
        }
    }
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        boolean vis[]=new boolean[V];
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.size();i++){
            int u=edges.get(i).get(0);
            int v=edges.get(i).get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int count=0;
        for(int i=0;i<V;i++){
            if(vis[i]==false){
                count++;
                dfs(i,adj,vis);
            }
        }
        return count;
    }
}