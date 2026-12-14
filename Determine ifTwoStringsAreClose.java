import java.util.* ;
import java.io.*; 
public class Solution {
    public static boolean stringChallenge(String str1, String str2) {
        int freq1[]=new int[26];
        int freq2[]=new int[26];
        for(int i=0;i<str1.length();i++){
            freq1[str1.charAt(i)-'a']++;
        }
        for(int i=0;i<str2.length();i++){
            freq2[str2.charAt(i)-'a']++;
        }
        // we cannt introduce new char
        // so freq might not match 
        // but atleast if one char exist in one then 
        // it should also exist in other
        for(int i=0;i<26;i++){
            if(freq1[i]==0 && freq2[i]>0){
                return false;
            }else if(freq1[i]>0 && freq2[i]==0){
                return false;
            }
                
        }
        Arrays.sort(freq1);
        Arrays.sort(freq2);
        return Arrays.equals(freq1,freq2);
    }
}
