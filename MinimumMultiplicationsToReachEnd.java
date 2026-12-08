class Solution {
    // bhai simple bfs hai
    // haar step ke liye cost is 1 
    // toh normal bfs kyu naa use kare
    // bfs guarantees to take us to dest with minimal edges
    // and her edge wt is 1 
    // thats what we want 
    // reach end with minimal cost
    
    class node{
        int v,steps;
        node(int v,int steps){
            this.v=v;
            this.steps=steps;
        }
    }
    public int minSteps(int[] arr, int start, int end) {
        if(start==end) return 0;
        Queue<node> q=new LinkedList<>();
        q.add(new node(start,0));
        HashSet<Integer> set=new HashSet<>();
        while(!q.isEmpty()){
            node temp=q.remove();
            for(int num:arr){
                int newNum=(temp.v*num)%1000;
                if(set.contains(newNum)){
                    continue;
                }
                if(newNum==end){
                    return temp.steps+1;
                }
                set.add(newNum);
                q.add(new node(newNum,temp.steps+1));
            }
        }
        return -1;
    }
}