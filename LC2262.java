class Solution {
    public long appealSum(String s) {
        int occ[]=new int[26];
        Arrays.fill(occ,-1);

        long ans=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            // Number of possible starting positions such that
            // current character is appearing for the first time
            // in the substring ending at i.
            int substringsEndingAtI=i-occ[ch-'a'];

            // Number of possible ending positions from i onwards.
            int substringStartingFromI=s.length()-i;

            // Update the last occurrence of current character.
            occ[ch-'a']=i;

            // Total substrings in which current character
            // contributes a new distinct character.
            ans+=(long)substringsEndingAtI*substringStartingFromI;
        }

        return ans;
    }
}