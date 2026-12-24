import java.util.* ;
import java.io.*; 
/****************************************************************

    Following is the class structure of the DLLNode class:

    class DLLNode {
    int data;
	DLLNode next, prev;

	DLLNode(int data) {
		this.data = data;
		this.next = null;
		this.prev = null;
	}
}

*****************************************************************/

public class Solution 
{
	public static DLLNode rotateDLL(DLLNode head, int k)
    {
		DLLNode tail=head;
		while(tail.next!=null){
			tail=tail.next;
		}
		tail.next=head;
		head.prev=tail;
		for(int i=0;i<k-1;i++){
			head=head.next;
		}
		DLLNode newHead=head.next;
		head.next=null;
		newHead.prev=null;
		return newHead;
	}
}

