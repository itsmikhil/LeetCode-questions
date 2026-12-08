class Solution {

    // DIjstra 
    // bass max edge wala path lena
    // o(elogv)
    class pair{
        int v;
        double prob;

        pair(int v,double prob){
            this.v=v;
            this.prob=prob;
        }
    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        ArrayList<ArrayList<pair>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            double prob=succProb[i];

            adj.get(u).add(new pair(v,prob));
            adj.get(v).add(new pair(u,prob));
        }
        double probs[]=new double[n];
        Arrays.fill(probs,0.0);
        probs[start]=1;
        PriorityQueue<pair> pq=new PriorityQueue<>((a,b)->{
            return Double.compare(b.prob,a.prob);
        });
        pq.add(new pair(start,1));
        while(!pq.isEmpty()){
            pair temp=pq.remove();
            if(temp.v==end){
                return temp.prob;
            }
            for(pair neigh:adj.get(temp.v)){
                if(probs[neigh.v]<probs[temp.v]*neigh.prob){
                    probs[neigh.v]=probs[temp.v]*neigh.prob;
                    pq.add(new pair(neigh.v,probs[neigh.v]));
                }
            }
        }
        // return prob[dest];
        
        return 0.0;
    }
}