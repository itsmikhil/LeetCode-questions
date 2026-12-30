/*********************************************************

 Following is the TreeNode structure:

 class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;
     TreeNode() {
         this.data = 0;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data) {
         this.data = data;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data, TreeNode left, TreeNode right) {
         this.data = data;
         this.left = left;
         this.right = right;
     }
 };
 ********************************************************/

public class Solution {
    static TreeNode helper(TreeNode root,TreeNode p,TreeNode q){
        if(root==null){
            return root;
        }
        if(p.data<root.data && q.data<root.data ){
            return helper(root.left,p,q);
        }else if(p.data>root.data && q.data>root.data){
            return helper(root.right,p,q);
        }
        return root;
    }
    public static TreeNode LCAinaBST(TreeNode root, TreeNode p, TreeNode q) {
        return helper(root,p,q);
    }
}