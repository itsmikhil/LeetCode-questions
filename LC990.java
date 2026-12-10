
class Solution {

    boolean dfs(int node, int target, ArrayList<ArrayList<Integer>> adj, boolean vis[]) {
        if(node == target) return true;

        vis[node] = true;

        for(int neigh : adj.get(node)) {
            if(!vis[neigh]) {
                if(dfs(neigh, target, adj, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equationsPossible(String[] equations) {

        // Create an adjacency list of 26 characters
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < 26; i++) {
            adj.add(new ArrayList<>());
        }

        // Process all == equations and create undirected edges
        for(String str : equations) {
            char firstChar = str.charAt(0);
            char secChar = str.charAt(3);

            if(str.charAt(1) == '=') {
                adj.get(firstChar - 'a').add(secChar - 'a');
                adj.get(secChar - 'a').add(firstChar - 'a');
            }
        }

        // For every != equation, run DFS from the first character
        for(String str : equations) {
            char firstChar = str.charAt(0);
            char secChar = str.charAt(3);

            if(str.charAt(1) == '!') {

                boolean vis[] = new boolean[26];

                // If the second character is reachable, return false
                if(dfs(firstChar - 'a', secChar - 'a', adj, vis)) {
                    return false;
                }
            }
        }

        // If all inequality equations pass, return true
        return true;
    }
}

class Solution {
    // sirf graph chamak jaaye wahi mushkil hai
    // baaki phir aasan hai 

    // sabse pehle == wale equations se comps bana lo
    // phir != wali eqn pe aao 
    // aur unka ultParent compare karke decide karo if they follow the condi or not

    // TC: n*alpha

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

        int findUltParent(int v){
            if(parent.get(v)==v){
                return v;
            }
            int getUltParent=findUltParent(parent.get(v));
            parent.set(v,getUltParent);
            return getUltParent;
        }

        void unionBySize(int u,int v){
            int ultParentOfU=findUltParent(u);
            int ultParentOfV=findUltParent(v);

            if(ultParentOfU==ultParentOfV){
                return;
            }

            int sizeOfUthComp=size.get(ultParentOfU);
            int sizeOfVthComp=size.get(ultParentOfV);

            if(sizeOfUthComp>sizeOfVthComp){
                parent.set(ultParentOfV,ultParentOfU);
                size.set(ultParentOfU,sizeOfUthComp+sizeOfVthComp);
            }else{
                parent.set(ultParentOfU,ultParentOfV);
                size.set(ultParentOfV,sizeOfVthComp+sizeOfUthComp);
            }
        }
    }

    public boolean equationsPossible(String[] equations) {

        DSU dsu = new DSU(26);

        // Process all == equations first
        for(String str : equations){
            char firstChar = str.charAt(0);
            char secChar = str.charAt(3);

            if(str.charAt(1) == '='){
                dsu.unionBySize(firstChar-'a',secChar-'a');
            }
        }

        // Process all != equations
        for(String str : equations){
            char firstChar = str.charAt(0);
            char secChar = str.charAt(3);

            if(str.charAt(1) == '!'){
                if(dsu.findUltParent(firstChar-'a') == 
                   dsu.findUltParent(secChar-'a')){
                    return false;
                }
            }
        }

        return true;
    }
}