class Solution {
    // >=
    static int ceil(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]>=target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return start;
    }
    // <=
    static int floor(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]<=target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return end;
    }
    int countFreq(int[] arr, int target) {
        int start=ceil(arr,target);
        int end=floor(arr,target);
        return end-start+1;
    }
}
