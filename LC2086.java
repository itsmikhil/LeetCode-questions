
class Solution {
    public int minimumBuckets(String hamsters) {
        // Greedy
        // mushkil nhi hai 
        // par thodha soochna padega
        // core logic prefer i+1 compared to i-1 for placing food -> logic written below
        
        int count=0;
        StringBuilder sb=new StringBuilder(hamsters);

        for(int i=0;i<sb.length();i++){
            char curr=sb.charAt(i);

            if(curr=='H'){

                // CASE 1: If the left position already has a bucket,
                // the current hamster is already fed. No need to do anything.
                if(i>0 && sb.charAt(i-1)=='F'){
                    continue;

                // CASE 2: If the right position already has a bucket,
                // the current hamster is already fed.
                }else if(i<sb.length()-1 && sb.charAt(i+1)=='F'){
                    continue;

                // CASE 3: Both sides are checked and no existing bucket
                // can feed this hamster. Try placing a bucket on the RIGHT.
                // GREEDY INTUITION:
                // Prefer i+1 over i-1 because a bucket at i+1
                // can potentially feed the upcoming hamster as well.
                // This avoids placing unnecessary buckets.
                }else if(i<sb.length()-1 && sb.charAt(i+1)=='.'){
                    sb.replace(i+1,i+2,"F");
                    count++;

                // CASE 4: Right side is unavailable, so try the LEFT.
                // The current hamster can still be fed by placing a bucket here.
                }else if(i>0 && sb.charAt(i-1)=='.'){
                    sb.replace(i-1,i,"F");
                    count++;

                // CASE 5: Neither side has an existing bucket
                // nor an empty position where we can place one.
                // Hence, feeding this hamster is impossible.
                }else{
                    return -1;
                }
            }
        }
        return count;
    }
}
