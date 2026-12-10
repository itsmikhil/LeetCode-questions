// Simple DSU
// Bas calc num of pairs efficient to avoid TLE

// Traverse all nodes and consider only ultimate parents (representatives).
// Each ultimate parent represents one connected component.
// Use the size of each component to count unreachable pairs.
// compSize * remaining = pairs between current component and unprocessed nodes.
// Each pair is counted exactly once.

class Solution {
    class DSU{
        int n;
        ArrayList<Integer> parent;
        ArrayList<Integer> size;
        DSU(int n){
            this.n=n;
            parent=new ArrayList<>();
            size=new ArrayList<>();
            for(int i=0;i<n;i++){
                parent.add(i);
                size.add(1);
            }
        }
        int findUltParent(int u){
            if(u==parent.get(u)){
                return u;
            }
            int getParent=findUltParent(parent.get(u));
            parent.set(u,getParent);
            return getParent;
        }
        void unionBySize(int u,int v){
            int ultParentU=findUltParent(u);
            int ultParentV=findUltParent(v);
            if(ultParentU==ultParentV){
                return;
            }
            int sizeOfUthComp=size.get(ultParentU);
            int sizeOfVthComp=size.get(ultParentV);
            if(sizeOfUthComp>sizeOfVthComp){
                parent.set(ultParentV,ultParentU);
                size.set(ultParentU,sizeOfUthComp+sizeOfVthComp);
            }else{
                parent.set(ultParentU,ultParentV);
                size.set(ultParentV,sizeOfUthComp+sizeOfVthComp);
            }
        }
    }
    
    public long countPairs(int n, int[][] edges) {
        DSU dsu=new DSU(n);

        for(int edge[]:edges){
            dsu.unionBySize(edge[0],edge[1]);
        }

        long ans=0;
        long remaining=n;

        for(int i=0;i<n;i++){
            if(dsu.findUltParent(i)==i){
                long compSize=dsu.size.get(i);

                remaining-=compSize;
                ans+=compSize*remaining;
            }
        }

        return ans;
    }

}