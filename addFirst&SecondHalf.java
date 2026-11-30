import java.util.* ;
import java.io.*; 


public class Solution {
	static Node reverse(Node head){
		Node next=head.next;
		Node curr=head;
		Node prev=null;
		while(curr!=null){
			next=curr.next;
			curr.next=prev;
			prev=curr;
			curr=next;
		}
		return prev;
	}
    public static Node addFirstAndSecondHalf(Node head) {
        // Write your code here.
		if(head==null || head.next==null){
			return head;
		}
		Node slow=head;
		Node fast=head;
		while(fast.next!=null && fast.next.next!=null){
			slow=slow.next;
			fast=fast.next.next;
		}
		Node secondHalf=slow.next;
		slow.next=null;
		Node firstHalf=head;
		firstHalf=reverse(firstHalf);
		Node result=firstHalf;
		secondHalf=reverse(secondHalf);
		int carry=0;
		Node prev=null;
		while(secondHalf!=null){
			int sum=firstHalf.data+secondHalf.data+carry;
			if(sum>9){
				carry=sum/10;
				sum%=10;
			}else{
				carry=0;
			}
			prev=firstHalf;
			firstHalf.data=sum;
			firstHalf=firstHalf.next;
			secondHalf=secondHalf.next;
		}
		if(carry>0){
			prev.next=new Node(carry);
		}

		result=reverse(result);
		while(result.data==0 && result.next!=null){
			result=result.next;
		}
		return result;
		 
    }
}