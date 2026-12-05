/* Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    int visited =0;
    int ans=-1;
    // static int helper(Node root)
    public int kthLargest(Node root, int k) {
        if(root==null){
            return -1;
        }
        int right=kthLargest(root.right,k);
        if(right!=-1){
            return right;
        }
        
        visited++;
        if(visited==k){
            return root.data;
        }
        
        int left=kthLargest(root.left,k);
        if(left!=-1){
            return left;
        }
        return -1;
    }
}