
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

class Solution {

    // Kahn's algorithm can be used for both topological sort and cycle detection.

    // For topo sort, we store the processed nodes in an answer list.
    // For cycle detection, if processed nodes < total nodes, cycle exists.

    // Nodes involved in a cycle never get indegree 0,
    // so they remain unprocessed.
    // Nodes depending on a cycle also remain unprocessed.

    // Why reverse Edges
    // Reverse the edges because we want to start from terminal nodes.
    // In the original graph, terminal nodes have outdegree 0.
    // After reversing, they have indegree 0.
    // Now we can apply normal Kahn's algorithm.
    // Process terminal nodes first and gradually find their predecessors.
    // Nodes that remain unprocessed are unsafe (cycle or lead to cycle).
    // o(v+e)
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans=new ArrayList<>();
        int indegree[]=new int[graph.length];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int neigh:graph[i]){
                adj.get(neigh).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int temp=q.poll();
            ans.add(temp);
            for(int neigh:adj.get(temp)){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.add(neigh);
                }
            }

        }
        Collections.sort(ans);
        return ans;
    }
}