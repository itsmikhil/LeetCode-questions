
class Solution {

    // DFS cycle detection
    // pathVis tells whether a node is currently in the recursion stack
    // isValid stores whether a node is safe or unsafe permanently
    // If a cycle is detected, all nodes leading to it become unsafe
    // Always reset pathVis when returning because it represents only the current DFS path

    // NOTE intitally all nodes are marked valid => isValid array

    boolean dfsCycle(int v,int graph[][],boolean vis[],boolean pathVis[],boolean isValid[]){

        vis[v]=true;
        pathVis[v]=true;

        for(int neigh:graph[v]){

            // If neighbour is already unsafe, current node is also unsafe
            if(isValid[neigh]==false){
                isValid[v]=false;
                pathVis[v]=false;
                return true;
            }

            // Explore an unvisited neighbour
            if(vis[neigh]==false){
                boolean ans=dfsCycle(neigh,graph,vis,pathVis,isValid);

                if(ans==true){
                    isValid[v]=false;
                    pathVis[v]=false;
                    return true;
                }

            }
            // Neighbour is already in current recursion path => cycle
            else if(pathVis[neigh]==true){
                isValid[v]=false;
                pathVis[v]=false;
                return true;
            }
        }

        // All neighbours are safe
        pathVis[v]=false;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {

        boolean vis[]=new boolean[graph.length];
        boolean pathVis[]=new boolean[graph.length];
        boolean isValid[]=new boolean[graph.length];

        Arrays.fill(isValid,true);

        List<Integer> list=new ArrayList<>();

        for(int i=0;i<graph.length;i++){
            if(vis[i]==false){
                dfsCycle(i,graph,vis,pathVis,isValid);
            }
        }

        for(int i=0;i<isValid.length;i++){
            if(isValid[i]==true){
                list.add(i);
            }
        }

        return list;
    }
}
