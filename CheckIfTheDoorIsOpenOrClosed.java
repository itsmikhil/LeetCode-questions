import java.util.* ;
import java.io.*; 
public class Solution {
    public static String doorStatus(int n) {
        // mathematical logic: if perfect sqaure then open
        // if not then close
        char arr[]=new char[n];
        Arrays.fill(arr,'0');
        for(int i=1;i*i<=n;i++){
            arr[i*i-1]='1';
        }
        return new String(arr);
    }
}
