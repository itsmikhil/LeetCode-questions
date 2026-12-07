class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {

        // mushkil nhi hai bass wahi edge creation samajh lo
        // baaki apna kahns(topo) he hai
        // o(v+e)
        // o(v)

        List<String> ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        // recipe -> index mapping
        HashMap<String,Integer> map=new HashMap<>();

        // index -> recipe mapping
        HashMap<Integer,String> reverseMap=new HashMap<>();

        // what if chai banani hai aur chai patti nhi hai
        // woh ye list basic ingredients check karne ke liye hai
        HashSet<String> ourSupplies=new HashSet<>();

        for(String supply:supplies){
            ourSupplies.add(supply);
        }

        for(int i=0;i<recipes.length;i++){
            map.put(recipes[i],i);
            reverseMap.put(i,recipes[i]);
        }

        for(int i=0;i<recipes.length;i++){
            adj.add(new ArrayList<>());
        }

        // apna topo wala indegree array
        int indegree[]=new int[recipes.length];

        for(int i=0;i<ingredients.size();i++){
            for(String ingredient:ingredients.get(i)){
                // ice tea baani hai woh yaa toh chai paati nhi hai ya phir chai banani nhi aati
                //  wahi  wala case jab basic ingredient available nhi hai 
                // yaa phir jo recipe as ingredient use ho rahi hai wohh avail nhi hai
                // toh uske indegree ko hum -1 mark kar denge
                // taaki woh kabhi q mai na jaaye 
                // also uspe dependent recipes bhi q mai na jaaye
                // hum ye isliye kar raha hai hai kyuki question expects jo bhi baaki possible recipes hai
                // woh dedo instead of returning empty array
                if(!ourSupplies.contains(ingredient) && !map.containsKey(ingredient)){
                    indegree[i]=-1;
                }

                if(map.containsKey(ingredient)){
                    // agar ek recipe he ingredient hai
                    // so independent recipe se dependent pe edge
                    // also dependent recipe ka indegree++
                    adj.get(map.get(ingredient)).add(i);
                    indegree[i]++;
                }
            }
        }

        Queue<Integer> q=new LinkedList<>();

        // indegree==0 wala q mai daalo
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int temp=q.poll();

            // index se Recipe Name wapas fetch karo
            ans.add(reverseMap.get(temp));

            // basic kahns algo
            for(int neigh:adj.get(temp)){
                // invalid recipe ko decrement nahi karna
                if(indegree[neigh]==-1) continue;

                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.add(neigh);
                }
            }
        }

        return ans;
    }
}