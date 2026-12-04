class Solution {
    public ArrayList<Integer> rightView(Node root) {
        // bfs
        ArrayList<Integer> list=new ArrayList<>();
        if(root==null){
            return list;
        }
        Queue<Node> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                Node temp=q.poll();
                if(i==size-1){
                    list.add(temp.data);
                }
                if(temp.left!=null){
                    q.add(temp.left);
                }
                if(temp.right!=null){
                    q.add(temp.right);
                }
            }
        }
        
        return list;
    }
}
class Solution {
    // recursive
    static void reversePreorder(Node root,int level,ArrayList<Integer> list){
        if(root==null){
            return;
        }
        if(list.size()==level){
            list.add(root.data);
        }
        reversePreorder(root.right,level+1,list);
        reversePreorder(root.left,level+1,list);
    }
    public ArrayList<Integer> rightView(Node root) {
        ArrayList<Integer> list=new ArrayList<>();
        reversePreorder(root,0,list);
        return list;
    }
}