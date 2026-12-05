class Solution {
    public String resultingString(String s) {
        // i was thinking of stringBuilder& its methods to edit string
        // but it is actually stack

        Stack<Character> st=new Stack<>();

        st.push(s.charAt(0));

        for(int i=1;i<s.length();i++){
            // just default initialize
            // will be replaced by st.peek() if stack is not empty
            // or else case op is done of s.push()
            char stackTopEl='-';
            
            if(!st.isEmpty()){
                stackTopEl=st.peek();
            }
            
            char currChar=s.charAt(i);
            
            // circular case handled with 25 for a,z case
            if(!st.isEmpty() && (Math.abs(stackTopEl-currChar)==1 || Math.abs(stackTopEl-currChar)==25)){
                st.pop();
            }else{
                st.push(currChar);
            }
        }
        
        StringBuilder sb=new StringBuilder();
        
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        
        return sb.reverse().toString();
    }
}