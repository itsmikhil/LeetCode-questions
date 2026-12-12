import java.util.* ;
import java.io.*; 
public class Solution {
    static void helper(char ch,StringBuilder sb,int n){
        for(int i=0;i<n;i++){
            sb.append(ch);
        }
    }
    public static String findShortestRoute(String str) {
        int x=0;
        int y=0;
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            if(curr=='N'){
                y++;
            }else if(curr=='S'){
                y--;
            }else if(curr=='E'){
                x++;
            }else if(curr=='W'){
                x--;
            }
        }
        StringBuilder sb=new StringBuilder();
        if(x>0){
            helper('E',sb,x);
            x=0;
        }
        if(y>0){
            helper('N',sb,y);
            y=0;
        }
        if(y<0){
            helper('S',sb,Math.abs(y));
            y=0;
        }
        if(x<0){
            helper('W',sb,Math.abs(x));
            x=0;
        }
        return sb.toString();
    }
}