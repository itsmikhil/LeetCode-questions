class Solution {
    // simple dp on strings hai
    // ussi ko memoize kiya hai
    int helper(String s,int idx,int dp[]){
        // completed string
        if(idx==s.length()){
            return 1;
        }

        if(dp[idx]!=-1){
            return dp[idx];
        }

        // invalid string as per question
        if(s.charAt(idx)=='0'){
            return 0;
        }

        // trying all possibilities 
        // 1026 -> [10,2,6][10,26]
        int ans=0;
        for(int len=1;idx+len<=s.length();len++){
            int num=Integer.parseInt(s.substring(idx,idx+len));
            if(num>=1 && num<=26){
                ans+=helper(s,idx+len,dp);
            }else if(num>26){
                break;
            }
        }

        return dp[idx]=ans;
    }
    public int numDecodings(String s) {
        int dp[]=new int[s.length()];
        Arrays.fill(dp,-1);

        return helper(s,0,dp);
    }
}
class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        int dp[]=new int[s.length()+1];

        // if(idx==s.length()){
        //     return 1;
        // }
        dp[n]=1;

        for(int idx=n-1;idx>=0;idx--){
            // as it is from mem
            if(s.charAt(idx)=='0'){
                dp[idx]=0;
            }

            int ans=0;
            for(int len=1;idx+len<=n;len++){
                int num=Integer.parseInt(s.substring(idx,idx+len));
                if(num>=1 && num<=26){
                    ans+=dp[idx+len];
                }else{
                    break;
                }
            }

            dp[idx]=ans;
        }

        return dp[0];
    }
}
