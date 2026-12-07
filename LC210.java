class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // topological sort
        // bfs(kahns)
        // dfs can also be done with stack
        // o(v+e)
        // o(v)

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        // Note direction of edge
        // [0, 1]
        // indicates that to take course 0 you have to first take course 1.
        // so 1 ka indegree zero hona chaiye 
        // means 1->0
        int indegree[]=new int[numCourses];
        for(int edge[]:prerequisites){
            int u=edge[0];
            int v=edge[1];
            adj.get(v).add(u);
            indegree[u]++;
        }
        int ans[]=new int[numCourses];
        int idx=0;
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int temp=q.poll();
            ans[idx]=temp;
            idx++;
            for(int neigh:adj.get(temp)){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.offer(neigh);
                }
            }
        }
        if(idx==ans.length){
            return ans;
        }else{
            return new int[0];
        }
    }
}


class Solution {

    // cycle detction using normal directed graph dfs(vis,pathVis) plus
    // for topoSort(stack)
    // O(V+E)
    // O(V)

    boolean dfs(int v,ArrayList<ArrayList<Integer>> adj,boolean vis[],boolean pathVis[],Stack<Integer> s){

        vis[v]=true;
        pathVis[v]=true;

        for(int neigh:adj.get(v)){

            if(vis[neigh]==false){
                boolean ans=dfs(neigh,adj,vis,pathVis,s);

                if(ans==true){
                    return true;
                }

            }else if(pathVis[neigh]==true){
                return true;
            }
        }

        // DFS is complete, so remove from current recursion path
        pathVis[v]=false;

        // Add node after exploring all neighbours
        s.add(v);

        return false;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {


        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        // Note direction of edge
        // [0, 1]
        // indicates that to take course 0 you have to first take course 1.
        // so 1 ka indegree zero hona chaiye
        // means 1->0

        for(int edge[]:prerequisites){
            int u=edge[0];
            int v=edge[1];
            adj.get(v).add(u);
        }

        int ans[]=new int[numCourses];
        int idx=0;

        boolean vis[]=new boolean[numCourses];
        boolean pathVis[]=new boolean[numCourses];

        Stack<Integer> s=new Stack<>();

        for(int i=0;i<numCourses;i++){

            if(vis[i]==false){

                boolean cycle=dfs(i,adj,vis,pathVis,s);

                // cycle detected
                if(cycle==true){
                    return new int[0];
                }
            }
        }

        // only when cycle is not detected
        while(!s.isEmpty()){
            ans[idx]=s.pop();
            idx++;
        }

        return ans;
    }
}