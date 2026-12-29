class Solution {
    int helper(int days[],int costs[],int idx,int lastValidity,int dp[][]){
        if(idx==days.length){
            return 0;
        }

        if(dp[idx][lastValidity+1]!=-1){
            return dp[idx][lastValidity+1];
        }

        int currDay=days[idx];

        int oneDay=Integer.MAX_VALUE;
        if(lastValidity==-1 || currDay>lastValidity){
            oneDay=costs[0]+helper(days,costs,idx+1,currDay,dp);
        }

        int oneWeek=Integer.MAX_VALUE;
        if(lastValidity==-1 || currDay>lastValidity){
            oneWeek=costs[1]+helper(days,costs,idx+1,currDay+6,dp);
        }

        int oneMonth=Integer.MAX_VALUE;
        if(lastValidity==-1 || currDay>lastValidity){
            oneMonth=costs[2]+helper(days,costs,idx+1,currDay+29,dp);
        }

        if(oneDay==Integer.MAX_VALUE && oneWeek==Integer.MAX_VALUE && oneMonth==Integer.MAX_VALUE){
            return dp[idx][lastValidity+1]=helper(days,costs,idx+1,lastValidity,dp);
        }

        return dp[idx][lastValidity+1]=Math.min(Math.min(oneDay,oneWeek),oneMonth);
    }

    public int mincostTickets(int[] days, int[] costs) {
        // 365 days + 29 extra days (if a 30-day pass is taken) + 1 (to handle -1 as an index)
        int dp[][]=new int[days.length][396];

        for(int row[]:dp){
            Arrays.fill(row,-1);
        }

        return helper(days,costs,0,-1,dp);
    }
}
class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        // 365 days + 29 extra days (if a 30-day pass is taken) + 1 (to handle -1 as an index)
        int dp[][]=new int[days.length+1][397];

        // if(idx==days.length) return 0;
        for(int j=0;j<397;j++){
            dp[days.length][j]=0;
        }

        for(int idx=days.length-1;idx>=0;idx--){
            int currDay=days[idx];

            for(int lastValidity=395;lastValidity>=-1;lastValidity--){
                int oneDay=Integer.MAX_VALUE;
                if(lastValidity==-1 || currDay>lastValidity){
                    oneDay=costs[0]+dp[idx+1][currDay+1];
                }

                int oneWeek=Integer.MAX_VALUE;
                if(lastValidity==-1 || currDay>lastValidity){
                    oneWeek=costs[1]+dp[idx+1][currDay+6+1];
                }

                int oneMonth=Integer.MAX_VALUE;
                if(lastValidity==-1 || currDay>lastValidity){
                    oneMonth=costs[2]+dp[idx+1][currDay+29+1];
                }

                if(oneDay==Integer.MAX_VALUE && oneWeek==Integer.MAX_VALUE && oneMonth==Integer.MAX_VALUE){
                    dp[idx][lastValidity+1]=dp[idx+1][lastValidity+1];
                }
                else{
                    dp[idx][lastValidity+1]=Math.min(Math.min(oneDay,oneWeek),oneMonth);
                }
            }
        }

        return dp[0][0];
    }
}