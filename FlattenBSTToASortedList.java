import java.util.* ;
import java.io.*; 
/************************************************************

 Following is the TreeNode class structure
     class TreeNode<T>
     {
         public:
             T data;
             TreeNode<T> left;
             TreeNode<T> right;

            TreeNode(T data)
            {
                this.data = data;
                left = null;
                right = null;
         }
     };
 ************************************************************/
public class Solution
{
    public static TreeNode<Integer> flatten(TreeNode<Integer> root)
    {
        if(root==null){
            return root;
        }
        TreeNode<Integer> left=flatten(root.left);
        root.left=null;
        TreeNode<Integer> head=left;
        if(left==null){
            head=root;
        }
        TreeNode<Integer> temp=left;
        while(temp!=null && temp.right!=null){
            temp=temp.right;
        }
        if(temp!=null){
            temp.right=root;
        }
        root.right=flatten(root.right);
        return head;

    }
}
