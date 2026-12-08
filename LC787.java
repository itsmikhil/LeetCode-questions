// Simple bfs with cost array 
// koyi extra dimaag nhi 
// bfs mai our steps are limited to k 
// bass itna he 

// simple dimaag se soochoge na dijstra ka kachra nikalne ke baad toh yahi sol
// khud likh sakta hai

// we are  taught that normal q BFS is used for uniform weights, but here we still use it
// because our processing depends on the number of flights (levels), not cost.
// Since flights are limited to k+1, we process level by level and use cost[]
// to keep track of the cheapest cost found so far.
// We don't need a PriorityQueue because we don't need to process the cheapest
// state first.

class Solution {
    class node{
        int v,cost;
        node(int v,int cost){
            this.v=v;
            this.cost=cost;
        }
    }

    class pair{
        int v,wt;
        pair(int v,int wt){
            this.v=v;
            this.wt=wt;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<pair>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int edge[]:flights){
            adj.get(edge[0]).add(new pair(edge[1],edge[2]));
        }

        Queue<node> q=new LinkedList<>();
        q.add(new node(src,0));

        int cost[]=new int[n];
        Arrays.fill(cost,Integer.MAX_VALUE);
        cost[src]=0;

        int steps=0;

        while(!q.isEmpty() && steps<=k){
            int size=q.size();

            for(int i=0;i<size;i++){
                node temp=q.remove();

                for(pair neigh:adj.get(temp.v)){
                    int newCost=temp.cost+neigh.wt;

                    if(cost[neigh.v]>newCost){
                        cost[neigh.v]=newCost;
                        q.add(new node(neigh.v,newCost));
                    }
                }
            }
            steps++;
        }

        return cost[dst]==Integer.MAX_VALUE?-1:cost[dst];
    }
}