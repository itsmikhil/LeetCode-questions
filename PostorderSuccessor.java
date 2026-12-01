import java.util.* ;
import java.io.*; 

/*******************************************************
Following is the BinaryTreeNode class structure

class BinaryTreeNode<T> {
    T data;
    BinaryTreeNode<T> left;
    BinaryTreeNode<T> right;
    
    public BinaryTreeNode(T data) {
        this.data = data;
    }
}
*******************************************************/

public class Solution
{    
	static boolean found=false;
	static int solve(BinaryTreeNode<Integer> root, int M){
		if(root==null){
			return -1;
		}
		int left=solve(root.left,M);
		if(left!=-1){
			return left;
		}
		int right=solve(root.right,M);
		if(right!=-1){
			return right;
		}
		if(found==true){
			found=false;
			return root.data;
		}
       if(root.data==M){
		   found=true;
	   }
		return -1;
	}
	public static int postOrderSuccessor(BinaryTreeNode<Integer> root, int M)
	{
		
		found=false;
		return solve(root,M);
	   
        
    }

}
