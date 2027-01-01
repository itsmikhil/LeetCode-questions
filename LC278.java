/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start=1;
        int end=n;
        while(start<=end){
            // note iske bina TLE aa raha tha
            int mid = start + (end - start) / 2;
            boolean midAns=isBadVersion(mid);
            if(midAns==true){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return start;
    }
}