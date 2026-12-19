class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx=0;
        for(String word:words){
            for(char ch:word.toCharArray()){
                // If s is not exhausted AND current character matches
                // then move to the next character in s.
                if(idx<s.length() && ch==s.charAt(idx)){
                    idx++;
                }else if (idx==s.length()){
                    // s has ended but the current word still has characters
                    // eg s="abc"
                    // words =["a","bcd"]
                    return false;
                }else{
                    // the current character does not match.
                    return false;
                }
            }
            // Entire current word is matched and s is also exhausted.
            // Hence, concatenation of complete words equals s.
            if(idx==s.length()){
                return true;
            }
        }
        // All words are exhausted, but s is still not completely matched.
        return false;
    }
}