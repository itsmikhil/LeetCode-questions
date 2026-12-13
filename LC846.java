class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        // simple put all els in treeMap with freq
        // not the function treeMap.firstKey()
        // it gives smallest key
        // use that and see if set ban raha hai 
        // agar haa toh update freq 
        // bass yahi baar baar hoga 
        
        if(hand.length%groupSize!=0){
            return false;
        }
        TreeMap<Integer,Integer> map=new TreeMap<>();
        for(int el:hand){
            map.putIfAbsent(el,0);
            map.put(el,map.get(el)+1);
        }
        while(map.size()>=groupSize){
            int smallest=map.firstKey();
            int minFreq=map.get(smallest);
            for(int i=1;i<groupSize;i++){
                if(!map.containsKey(smallest+i)){
                    return false;
                }
                minFreq=Math.min(minFreq,map.get(smallest+i));
            }
            // i was starting this loop from 1 because of which smallest ki fre subtract he nhi ho rahi 
            // thi
            for(int i=0;i<groupSize;i++){
                int get=map.get(smallest+i);
                if(get-minFreq==0){
                    map.remove(smallest+i);
                }else{
                    map.put(smallest+i,get-minFreq);
                }
            }
        }
        return map.size()==0;
    }
}