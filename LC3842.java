class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set=new TreeSet<>();

        for(int bulb:bulbs){
            if(set.contains(bulb)){
                set.remove(bulb);
            }else{
                set.add(bulb);
            }
        }
        
        List<Integer> ans=new ArrayList<>();
        for(Integer el:set){
            ans.add(el);
        }
        
        return ans;
    }
}