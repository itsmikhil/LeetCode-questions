/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    static void preorder(Node root,HashMap<Node,Node> parentMap,Node parent){
        if(root==null){
            return;
        }
        if(parent!=null){
            parentMap.put(root,parent);
        }
        preorder(root.left,parentMap,root);
        preorder(root.right,parentMap,root);
    }
    static Node findTarget(Node root,int target){
        if(root==null){
            return null;
        }
        if(root.data==target){
            return root;
        }
        Node left=findTarget(root.left,target);
        if(left!=null){
            return left;
        }
        Node right=findTarget(root.right,target);
        if(right!=null){
            return right;
        }
        return null;
    }
    public int minTime(Node root, int target) {
        HashMap<Node,Node> parentMap=new HashMap<>();
        preorder(root,parentMap,null);
        
        Queue<Node> q=new LinkedList<>();
        HashSet<Node> vis=new HashSet<>();
        Node targetNode=findTarget(root,target);
         q.offer(targetNode);
         vis.add(targetNode);
         int time=0;
         while(!q.isEmpty()){
             int size=q.size();
             boolean burned=false;
             for(int i=0;i<size;i++){
                 Node temp=q.poll();
                 
                 if(parentMap.containsKey(temp) && !vis.contains(parentMap.get(temp))){
                     vis.add(parentMap.get(temp));
                     q.offer(parentMap.get(temp));
                     burned=true;
                 }
                 
                 if(temp.left!=null && !vis.contains(temp.left)){
                     vis.add(temp.left);
                     q.offer(temp.left);
                     burned=true;
                 }
                 
                 if(temp.right!=null && !vis.contains(temp.right)){
                     vis.add(temp.right);
                     q.offer(temp.right);
                     burned=true;
                 }
             }
             if(burned==true){
                time++;
             }
         }
         return time;
        
    }
}