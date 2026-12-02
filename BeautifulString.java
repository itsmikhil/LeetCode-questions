public class Solution {
    public static int makeBeautiful(String str) {
        // for cases like "01010010101"
        char curr1='0';
        char curr2='0';
        if(str.charAt(0)=='0'){
            curr1='0';
            curr2='1';
        }else{
            curr1='1';
            curr2='0';
        }
        int numOfOps1=0;
        int numOfOps2=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=curr1){
                numOfOps1++;
            }
            curr1=curr1=='0'?'1':'0';
            if(str.charAt(i)!=curr2){
                numOfOps2++;
            }
            curr2=curr2=='0'?'1':'0';
        }
        return Math.min(numOfOps2,numOfOps1);
    }
}