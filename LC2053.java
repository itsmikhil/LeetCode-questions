class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        // to maintain original insertion order
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();

        for(String str:arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        int count=0;

        for(Map.Entry<String,Integer> entry:map.entrySet()){
            if(entry.getValue()==1){
                count++;
            }
            if(count==k){
                return entry.getKey();
            }
        }

        return "";
    }
}