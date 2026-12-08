class Solution {
    // Kahns + DP
    // jin nodes ki indegree zero hai malab woh independent nodes hai
    // waha se traversal start karo

    // bas ye samjh loge toh question aasan ho jayega
    // aur question says "Return the minimum number of months needed to complete all the courses."
    // but in other words it means maxTime to complete a single Task(including use ancestors ka time)
    // will be the ans 
    // sahi baat hai ki nhi ?

    // u-> prerequisite 
    // v-> curr Course
    // maxTime[v] = max(maxTime[v], maxTime[u] + time[v])

    // o(v+e)
    // o(v)

    public int minimumTime(int n, int[][] relations, int[] time) {
        int indegree[]=new int[n];

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int edge[]:relations){
            int u=edge[0]-1;
            int v=edge[1]-1;
            adj.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> q=new LinkedList<>();

        int maxTime[]=new int[n];
        Arrays.fill(maxTime,Integer.MIN_VALUE);

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
                maxTime[i]=time[i];
            }
        }

        while(!q.isEmpty()){
            int temp=q.poll();
            for(int neigh:adj.get(temp)){
                indegree[neigh]--;
                // Keep updating the time because a course may have multiple prerequisites.
                // Add it to queue only after all prerequisites are completed.
                maxTime[neigh]=Math.max(maxTime[neigh],maxTime[temp]+time[neigh]);
                if(indegree[neigh]==0){
                    q.add(neigh);
                }
            }
        }

        int max=Integer.MIN_VALUE;
        for(int el:maxTime){
            max=Math.max(max,el);
        }
        
        return max;
    }
}