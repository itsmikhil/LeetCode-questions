import java.util.* ;
import java.io.*; 
import java.util.ArrayList;

public class Solution 
{
	public static int countCustomers(ArrayList<Integer> arr, int k) 
    {
		int avail=k;
		int miss=0;
		HashSet<Integer> customers=new HashSet<>();
		HashSet<Integer> occ=new HashSet<>();
		for(int i=0;i<arr.size();i++){
			int curr=arr.get(i);
			if(occ.contains(curr)){
				avail++;
				occ.remove(curr);
				customers.remove(curr);
				continue;
			}else if(!customers.contains(curr) && avail>0){
				avail--;
				occ.add(curr);
			}else if(!customers.contains(curr)){
				miss++;
			}else if(customers.contains(curr)){
				customers.remove(curr);
				continue;
			}
			customers.add(curr);
			// System.out.printf("%d %d %d\n",curr,avail,miss);

			
		}
		return miss;
	}
}